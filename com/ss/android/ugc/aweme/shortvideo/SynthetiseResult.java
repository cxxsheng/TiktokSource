package com.ss.android.ugc.aweme.shortvideo;

import X.C289190BFa;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public final class SynthetiseResult implements Cloneable {
    public float audioLength;
    public String cpuName;
    public int draftHardEncode;
    public EditPreviewInfo editPreviewInfo;
    public int editPreviewTimeCount;
    public int effect;
    public int[] effectArray;
    public String fastImportResolution;
    public int filterIndex;
    public int flags;
    public String gpuName;
    public boolean hasSubtitle;
    public boolean isEnableFpsSet;
    public boolean isFastImport;
    public boolean isFromDraft;
    public int isMusic;
    public boolean isNewFramework;
    public ArrayList<String> mSkipFrameLogList;
    public int musicType;
    public String outputFile;
    public VideoFileInfo outputVideoFileInfo;
    public String outputWavFile;
    public int ret;
    public String reverseFile;
    public int segmentCount;
    public List<C289190BFa> smartCompileSettings;
    public int specialPoints;
    public int synthetiseCPUEncode;
    public String tabName;
    public List<String> texts;
    public long unableRemuxCode;
    public boolean useSmartCompile;
    public int videoHeight;
    public float videoLength;
    public int videoWidth;
    public boolean needRecode = true;
    public int compileLevel = -1;
    public long syntheticStartMs = -1;
    public long syntheticEndMs = -1;
    public long beforeCompileMs = -1;

    public long getBeforeCompileMs() {
        return this.beforeCompileMs;
    }

    public ArrayList<String> getSkipFrameLogList() {
        return this.mSkipFrameLogList;
    }

    public long getSyntheticEndMs() {
        return this.syntheticEndMs;
    }

    public long getSyntheticStartMs() {
        return this.syntheticStartMs;
    }

    public String getTabName() {
        return this.tabName;
    }

    public int getFps() {
        VideoFileInfo videoFileInfo = this.outputVideoFileInfo;
        if (videoFileInfo == null) {
            return 0;
        }
        return videoFileInfo.getFps();
    }

    public int getReportHardEncode() {
        return ((this.synthetiseCPUEncode ^ 1) * 10) + this.draftHardEncode;
    }

    public boolean isUsingVECompiler() {
        if ((this.flags & 1) == 1) {
            return true;
        }
        return false;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public SynthetiseResult m968clone() {
        try {
            return (SynthetiseResult) super.clone();
        } catch (CloneNotSupportedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.syn10", "clo1", "java/lang/CloneNotSupportedException", ProfileManager.VERSION);
            throw new AssertionError();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00cc A[Catch: NullPointerException -> 0x0208, TryCatch #10 {NullPointerException -> 0x0208, blocks: (B:13:0x008d, B:15:0x00cc, B:16:0x00d4, B:18:0x00da, B:19:0x00ef, B:27:0x01e3), top: B:70:0x008d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 838
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.SynthetiseResult.toString():java.lang.String");
    }

    public void setBeforeCompileMs(long j) {
        this.beforeCompileMs = j;
    }

    public void setSkipFrameLogList(ArrayList<String> arrayList) {
        this.mSkipFrameLogList = arrayList;
    }

    public void setSyntheticEndMs(long j) {
        this.syntheticEndMs = j;
    }

    public void setSyntheticStartMs(long j) {
        this.syntheticStartMs = j;
    }

    public void setTabName(String str) {
        this.tabName = str;
    }
}
