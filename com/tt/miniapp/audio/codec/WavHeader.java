package com.tt.miniapp.audio.codec;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* loaded from: classes30.dex */
public class WavHeader {
    public int mAvgBytesPerSec;
    public short mBitsPerSample;
    public short mBlockAlign;
    public short mChannels;
    public int mDataHdrLeth;
    public int mFileLength;
    public int mFmtHdrLeth;
    public short mFormatTag;
    public int mSamplesPerSec;
    public static final char[] FIELD_ID = {'R', 'I', 'F', 'F'};
    public static final char[] WAVE_TAG = {'W', 'A', 'V', 'E'};
    public static final char[] FMT_HDR_ID = {'f', 'm', 't', ' '};
    public static final char[] DATA_HDR_ID = {'d', 'a', 't', 'a'};

    public byte[] getHeaderByteArray() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        WriteCharToByte(byteArrayOutputStream, FIELD_ID);
        WriteIntToByte(byteArrayOutputStream, this.mFileLength);
        WriteCharToByte(byteArrayOutputStream, WAVE_TAG);
        WriteCharToByte(byteArrayOutputStream, FMT_HDR_ID);
        WriteIntToByte(byteArrayOutputStream, this.mFmtHdrLeth);
        WriteShortToByte(byteArrayOutputStream, this.mFormatTag);
        WriteShortToByte(byteArrayOutputStream, this.mChannels);
        WriteIntToByte(byteArrayOutputStream, this.mSamplesPerSec);
        WriteIntToByte(byteArrayOutputStream, this.mAvgBytesPerSec);
        WriteShortToByte(byteArrayOutputStream, this.mBlockAlign);
        WriteShortToByte(byteArrayOutputStream, this.mBitsPerSample);
        WriteCharToByte(byteArrayOutputStream, DATA_HDR_ID);
        WriteIntToByte(byteArrayOutputStream, this.mDataHdrLeth);
        byteArrayOutputStream.flush();
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArrayOutputStream.close();
        return byteArray;
    }

    private void WriteCharToByte(ByteArrayOutputStream byteArrayOutputStream, char[] cArr) {
        for (char c : cArr) {
            byteArrayOutputStream.write(c);
        }
    }

    private void WriteShortToByte(ByteArrayOutputStream byteArrayOutputStream, int i) throws IOException {
        byteArrayOutputStream.write(new byte[]{(byte) ((i << 24) >> 24), (byte) ((i << 16) >> 24)});
    }

    private void WriteIntToByte(ByteArrayOutputStream byteArrayOutputStream, int i) throws IOException {
        byteArrayOutputStream.write(new byte[]{(byte) ((i << 24) >> 24), (byte) ((i << 16) >> 24), (byte) ((i << 8) >> 24), (byte) (i >> 24)});
    }
}
