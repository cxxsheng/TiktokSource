package com.tt.miniapp.audio.codec;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.service.protocol.media.entity.AudioRecorderConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/* loaded from: classes30.dex */
public class PcmToWav {
    public static void clearFiles(List<String> list) {
        for (int i = 0; i < list.size(); i++) {
            File file = new File(list.get(i));
            if (file.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
        }
    }

    public static boolean mergePCMFilesToWAVFile(List<String> list, String str, AudioRecorderConfig audioRecorderConfig) throws IOException {
        File[] fileArr = new File[list.size()];
        int size = list.size();
        int length = 0;
        for (int i = 0; i < size; i++) {
            File file = new File(list.get(i));
            fileArr[i] = file;
            length = (int) (length + file.length());
        }
        WavHeader wavHeader = new WavHeader();
        wavHeader.mFileLength = length + 36;
        wavHeader.mFmtHdrLeth = 16;
        wavHeader.mBitsPerSample = (short) audioRecorderConfig.getEncodeBitRate();
        wavHeader.mChannels = audioRecorderConfig.getNumberOfChannels();
        wavHeader.mFormatTag = (short) 1;
        int sampleRate = audioRecorderConfig.getSampleRate();
        wavHeader.mSamplesPerSec = sampleRate;
        short s = (short) ((wavHeader.mChannels * wavHeader.mBitsPerSample) / 8);
        wavHeader.mBlockAlign = s;
        wavHeader.mAvgBytesPerSec = s * sampleRate;
        wavHeader.mDataHdrLeth = length;
        try {
            byte[] headerByteArray = wavHeader.getHeaderByteArray();
            if (headerByteArray.length != 44) {
                return false;
            }
            File file2 = new File(str);
            if (file2.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
            }
            try {
                byte[] bArr = new byte[4096];
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(str));
                bufferedOutputStream.write(headerByteArray, 0, headerByteArray.length);
                for (int i2 = 0; i2 < size; i2++) {
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(fileArr[i2]));
                    for (int i3 = bufferedInputStream.read(bArr); i3 != -1; i3 = bufferedInputStream.read(bArr)) {
                        bufferedOutputStream.write(bArr);
                    }
                    bufferedInputStream.close();
                }
                bufferedOutputStream.close();
                clearFiles(list);
                BdpLogger.i("tma_PcmToWav", "mergePCMFilesToWAVFile  success!", new SimpleDateFormat("yyyy-MM-dd hh:mm").format(new Date()));
                return true;
            } catch (FileNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.au.cod1.pc", "merpcmfil3twavfi", "java/io/FileNotFoundException", ProfileManager.VERSION);
                BdpLogger.e("tma_PcmToWav", e.getMessage());
                return false;
            } catch (IOException e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.au.cod1.pc", "merpcmfil3twavfi", "java/io/IOException", ProfileManager.VERSION);
                BdpLogger.e("tma_PcmToWav", e2.getMessage());
                return false;
            }
        } catch (IOException e3) {
            CatcherTrace.reportThrowable(e3, "c.tt.m.au.cod1.pc", "merpcmfil3twavfi", "java/io/IOException", ProfileManager.VERSION);
            BdpLogger.e("tma_PcmToWav", e3.getMessage());
            return false;
        }
    }

    public static boolean makePCMFileToWAVFile(String str, String str2, boolean z, AudioRecorderConfig audioRecorderConfig) throws IOException {
        try {
            File file = new File(str);
            if (!file.exists()) {
                return false;
            }
            int length = (int) file.length();
            WavHeader wavHeader = new WavHeader();
            wavHeader.mFileLength = length + 36;
            wavHeader.mFmtHdrLeth = 16;
            wavHeader.mBitsPerSample = (short) 16;
            wavHeader.mChannels = audioRecorderConfig.getNumberOfChannels();
            wavHeader.mFormatTag = (short) 1;
            int sampleRate = audioRecorderConfig.getSampleRate();
            wavHeader.mSamplesPerSec = sampleRate;
            short s = (short) ((wavHeader.mChannels * wavHeader.mBitsPerSample) / 8);
            wavHeader.mBlockAlign = s;
            wavHeader.mAvgBytesPerSec = s * sampleRate;
            wavHeader.mDataHdrLeth = length;
            try {
                byte[] headerByteArray = wavHeader.getHeaderByteArray();
                if (headerByteArray.length != 44) {
                    return false;
                }
                File file2 = new File(str2);
                if (file2.exists()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                }
                try {
                    byte[] bArr = new byte[4096];
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(str2));
                    bufferedOutputStream.write(headerByteArray, 0, headerByteArray.length);
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                    for (int i = bufferedInputStream.read(bArr); i != -1; i = bufferedInputStream.read(bArr)) {
                        bufferedOutputStream.write(bArr);
                    }
                    bufferedInputStream.close();
                    bufferedOutputStream.close();
                    if (z) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    }
                    BdpLogger.i("tma_PcmToWav", "makePCMFileToWAVFile  success!", new SimpleDateFormat("yyyy-MM-dd hh:mm").format(new Date()));
                    return true;
                } catch (FileNotFoundException e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.au.cod1.pc", "makpcmfitwavfi", "java/io/FileNotFoundException", ProfileManager.VERSION);
                    BdpLogger.e("tma_PcmToWav", e.getMessage());
                    return false;
                } catch (IOException e2) {
                    CatcherTrace.reportThrowable(e2, "c.tt.m.au.cod1.pc", "makpcmfitwavfi", "java/io/IOException", ProfileManager.VERSION);
                    BdpLogger.e("tma_PcmToWav", e2.getMessage());
                    return false;
                }
            } catch (IOException e3) {
                CatcherTrace.reportThrowable(e3, "c.tt.m.au.cod1.pc", "makpcmfitwavfi", "java/io/IOException", ProfileManager.VERSION);
                BdpLogger.e("tma_PcmToWav", e3.getMessage());
                return false;
            }
        } catch (NullPointerException e4) {
            CatcherTrace.reportThrowable(e4, "c.tt.m.au.cod1.pc", "makpcmfitwavfi", "java/lang/NullPointerException", ProfileManager.VERSION);
            BdpLogger.e("tma_PcmToWav", "Maybe called recorder stop before start. Can't find pcm file. Path: ", str);
            return false;
        }
    }
}
