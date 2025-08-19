package com.bytedance.minigame.webglgame;

import android.content.Context;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.File;
import java.util.Objects;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class StarkWebGLFontMgr {
    public static final StarkWebGLFontMgr INSTANCE = new StarkWebGLFontMgr();

    public interface LoadFontListener {
        void onFailed(String str);

        void onSuccess(FontData fontData, boolean z);
    }

    public static final class FontData {
        public final File fontFile;
        public final String fontMd5;
        public final String fontName;
        public final String fontUrl;

        private Object[] getObjects() {
            return new Object[]{this.fontUrl, this.fontName, this.fontMd5, this.fontFile};
        }

        public final FontData copy(String fontUrl, String fontName, String fontMd5, File fontFile) {
            Intrinsics.checkNotNullParameter(fontUrl, "fontUrl");
            Intrinsics.checkNotNullParameter(fontName, "fontName");
            Intrinsics.checkNotNullParameter(fontMd5, "fontMd5");
            Intrinsics.checkNotNullParameter(fontFile, "fontFile");
            return new FontData(fontUrl, fontName, fontMd5, fontFile);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof FontData) {
                return CheckNpe.checkEqual(((FontData) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("StarkWebGLFontMgr$FontData:%s,%s,%s,%s", getObjects());
        }

        public final File getFontFile() {
            return this.fontFile;
        }

        public final String getFontMd5() {
            return this.fontMd5;
        }

        public final String getFontName() {
            return this.fontName;
        }

        public final String getFontUrl() {
            return this.fontUrl;
        }

        public FontData(String fontUrl, String fontName, String fontMd5, File fontFile) {
            Intrinsics.checkNotNullParameter(fontUrl, "fontUrl");
            Intrinsics.checkNotNullParameter(fontName, "fontName");
            Intrinsics.checkNotNullParameter(fontMd5, "fontMd5");
            Intrinsics.checkNotNullParameter(fontFile, "fontFile");
            this.fontUrl = fontUrl;
            this.fontName = fontName;
            this.fontMd5 = fontMd5;
            this.fontFile = fontFile;
        }
    }

    public final synchronized void loadFont(Context context, LoadFontListener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS536S0200000_11(listener, context, 69));
    }
}
