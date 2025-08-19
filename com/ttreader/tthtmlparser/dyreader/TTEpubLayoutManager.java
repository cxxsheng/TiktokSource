package com.ttreader.tthtmlparser.dyreader;

import X.C2222871BsY;
import X.C2223201Bt5;
import com.GlobalProxyLancet;
import com.ttreader.tttext.dyreader.JavaFontManager;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* loaded from: classes43.dex */
public class TTEpubLayoutManager {
    public final Config config_;
    public final long instance_;
    public final JavaLayoutCallback layout_callback_;
    public final JavaResourceCallback resource_callback_;

    private native void nativeCancelParse(long j);

    private native long nativeCreateManager(long j);

    private native void nativeDestroyManager(long j);

    private native boolean nativeDistributePage(long j, long j2, float f, int i, boolean z);

    public static native void nativeInitialCache();

    private native void nativeNotifyParagraph(long j, long j2, long j3);

    private native void nativeParserAndLayoutHtml(long j, byte[] bArr, float f, long j2);

    private native void nativeRelayout(long j, long j2, long j3, float f, float f2, float f3, int i);

    private native void nativeResetCallbackCache(long j);

    public static class Config {
        public final long instance_ = nativeCreateConfig();

        private native long nativeCreateConfig();

        private native void nativeDestroyConfig(long j);

        private native void nativeSetLayoutCallback(long j, long j2);

        private native void nativeSetResourceCallback(long j, long j2);

        private native void nativeUpdateConfig(long j, byte[] bArr);

        public long GetInstance() {
            return this.instance_;
        }

        public void finalize() throws Throwable {
            super.finalize();
            nativeDestroyConfig(this.instance_);
        }

        public void SetLayoutCallback(JavaLayoutCallback javaLayoutCallback) {
            nativeSetLayoutCallback(this.instance_, javaLayoutCallback.GetInstance());
        }

        public void SetResourceCallback(JavaResourceCallback javaResourceCallback) {
            nativeSetResourceCallback(this.instance_, javaResourceCallback.GetInstance());
        }

        public void UpdateConfig(TTEpubLayoutConfig tTEpubLayoutConfig, C2222871BsY c2222871BsY) {
            nativeUpdateConfig(this.instance_, ConvertParserInput(tTEpubLayoutConfig, c2222871BsY));
        }

        private byte[] ConvertParserInput(TTEpubLayoutConfig tTEpubLayoutConfig, C2222871BsY c2222871BsY) throws IOException {
            int i;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            try {
                C2223201Bt5 c2223201Bt5 = new C2223201Bt5();
                c2223201Bt5.LIZ = tTEpubLayoutConfig.textFont;
                dataOutputStream.writeFloat(TTEpubUtils.Px2Dp(tTEpubLayoutConfig.width));
                dataOutputStream.writeFloat(TTEpubUtils.Px2Dp(tTEpubLayoutConfig.height));
                dataOutputStream.writeFloat(72.0f);
                c2222871BsY.getClass();
                dataOutputStream.writeInt(JavaFontManager.GetInstance().RegisterFont(c2223201Bt5));
                dataOutputStream.writeFloat(TTEpubUtils.Px2Dp(tTEpubLayoutConfig.textFontSize));
                dataOutputStream.writeInt(JavaFontManager.GetInstance().RegisterFont(c2223201Bt5));
                dataOutputStream.writeFloat(TTEpubUtils.Px2Dp(tTEpubLayoutConfig.titleFontSize));
                dataOutputStream.writeFloat(TTEpubUtils.Px2Dp(tTEpubLayoutConfig.lineSpace));
                dataOutputStream.writeFloat(TTEpubUtils.Px2Dp(tTEpubLayoutConfig.paragraphSpace));
                dataOutputStream.writeFloat(TTEpubUtils.Px2Dp(tTEpubLayoutConfig.titleLineSpace));
                dataOutputStream.writeInt(tTEpubLayoutConfig.textColor);
                dataOutputStream.writeInt(tTEpubLayoutConfig.textAlignment.ordinal());
                dataOutputStream.writeFloat(TTEpubUtils.Px2Dp(tTEpubLayoutConfig.titleBeforeOffset));
                dataOutputStream.writeFloat(TTEpubUtils.Px2Dp(tTEpubLayoutConfig.titleAfterOffset));
                if (tTEpubLayoutConfig.autoFirstLineIndent) {
                    i = 1;
                } else {
                    i = 0;
                }
                dataOutputStream.writeInt(i);
                byte[] bytes = tTEpubLayoutConfig.chapterID.getBytes();
                dataOutputStream.writeInt(bytes.length);
                dataOutputStream.write(bytes);
                byte[] bytes2 = tTEpubLayoutConfig.defaultCss.getBytes();
                dataOutputStream.writeInt(bytes2.length);
                dataOutputStream.write(bytes2);
                byte[] bytes3 = tTEpubLayoutConfig.preferCss.getBytes();
                dataOutputStream.writeInt(bytes3.length);
                dataOutputStream.write(bytes3);
                dataOutputStream.writeBoolean(tTEpubLayoutConfig.enableHyphenate);
                dataOutputStream.writeBoolean(tTEpubLayoutConfig.continuousLayout);
                dataOutputStream.writeFloat(tTEpubLayoutConfig.line_height_scale_);
                dataOutputStream.writeBoolean(tTEpubLayoutConfig.line_height_round_to_even);
                dataOutputStream.writeBoolean(tTEpubLayoutConfig.line_gap_split_);
                dataOutputStream.writeBoolean(tTEpubLayoutConfig.punctuation_compress_);
                dataOutputStream.writeByte(tTEpubLayoutConfig.inline_punctuation_compress_.ordinal());
                dataOutputStream.writeFloat(tTEpubLayoutConfig.punctuation_compress_rate_);
                dataOutputStream.writeBoolean(tTEpubLayoutConfig.line_break_simplify_);
                dataOutputStream.writeInt(tTEpubLayoutConfig.line_break_limit_);
                dataOutputStream.writeBoolean(tTEpubLayoutConfig.css_line_height_);
                dataOutputStream.writeBoolean(tTEpubLayoutConfig.clearImageIndent);
                dataOutputStream.writeFloat(tTEpubLayoutConfig.font_px_to_em_scale);
                dataOutputStream.writeFloat(tTEpubLayoutConfig.font_size_limit_em);
                dataOutputStream.writeFloat(TTEpubUtils.Px2Dp(tTEpubLayoutConfig.screenWidth));
                dataOutputStream.writeFloat(TTEpubUtils.Px2Dp(tTEpubLayoutConfig.screenHeight));
                dataOutputStream.writeFloat(TTEpubUtils.Px2Dp(tTEpubLayoutConfig.insetTop));
                dataOutputStream.writeFloat(TTEpubUtils.Px2Dp(tTEpubLayoutConfig.insetLeft));
                dataOutputStream.writeFloat(TTEpubUtils.Px2Dp(tTEpubLayoutConfig.insetRight));
                dataOutputStream.writeFloat(TTEpubUtils.Px2Dp(tTEpubLayoutConfig.insetBottom));
                dataOutputStream.writeBoolean(tTEpubLayoutConfig.hideFanqieTypeImageNode);
                dataOutputStream.writeBoolean(tTEpubLayoutConfig.constraintImageSize);
                dataOutputStream.writeBoolean(tTEpubLayoutConfig.darkTheme);
            } catch (IOException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            return byteArrayOutputStream.toByteArray();
        }
    }

    public void cancelParse() {
        nativeCancelParse(this.instance_);
    }

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("TTHtmlParser_dyreader");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("tttext_dyreader");
        nativeInitialCache();
    }

    public void finalize() throws Throwable {
        super.finalize();
        nativeDestroyManager(this.instance_);
    }

    public void NotifyAllParagraphs(TTEpubChapter tTEpubChapter) {
        this.resource_callback_.SetResourceManager(tTEpubChapter.GetResourceManager());
        nativeNotifyParagraph(this.instance_, tTEpubChapter.GetInstance(), this.config_.GetInstance());
    }

    public TTEpubLayoutManager(IResourceCallback iResourceCallback, ILayoutCallback iLayoutCallback) {
        JavaResourceCallback javaResourceCallback = new JavaResourceCallback(iResourceCallback);
        this.resource_callback_ = javaResourceCallback;
        JavaLayoutCallback javaLayoutCallback = new JavaLayoutCallback(iLayoutCallback);
        this.layout_callback_ = javaLayoutCallback;
        javaLayoutCallback.SetResourceCallback(javaResourceCallback.GetInstance());
        Config config = new Config();
        this.config_ = config;
        config.SetResourceCallback(javaResourceCallback);
        config.SetLayoutCallback(javaLayoutCallback);
        this.instance_ = nativeCreateManager(config.GetInstance());
    }

    public boolean distributePage(TTEpubChapter tTEpubChapter, float f, int i) {
        return distributePage(tTEpubChapter, f, i, true);
    }

    public TTEpubChapter parserAndLayoutChapter(String str, TTEpubLayoutConfig tTEpubLayoutConfig, float f) {
        nativeResetCallbackCache(this.resource_callback_.GetInstance());
        TTEpubUtils.SetDpi(tTEpubLayoutConfig.dpi);
        C2222871BsY c2222871BsY = new C2222871BsY();
        this.resource_callback_.SetResourceManager(c2222871BsY);
        this.layout_callback_.SetManager(c2222871BsY);
        this.resource_callback_.SetFallbackFont(tTEpubLayoutConfig.textFont);
        this.config_.UpdateConfig(tTEpubLayoutConfig, c2222871BsY);
        this.resource_callback_.OnParseStart();
        nativeParserAndLayoutHtml(this.instance_, str.getBytes(), TTEpubUtils.Px2Dp(f), this.config_.GetInstance());
        this.resource_callback_.OnParserFinished();
        this.layout_callback_.OnLayoutFinished();
        return this.layout_callback_.result_chapter_;
    }

    public boolean distributePage(TTEpubChapter tTEpubChapter, float f, int i, boolean z) {
        return nativeDistributePage(this.instance_, tTEpubChapter.GetInstance(), TTEpubUtils.Px2Dp(f), i, z);
    }

    public void relayoutChapter(TTEpubChapter tTEpubChapter, TTEpubLayoutConfig tTEpubLayoutConfig, float f, float f2, float f3, int i) {
        this.resource_callback_.SetResourceManager(tTEpubChapter.GetResourceManager());
        this.layout_callback_.SetManager(tTEpubChapter.GetResourceManager());
        this.resource_callback_.SetFallbackFont(tTEpubLayoutConfig.textFont);
        this.config_.UpdateConfig(tTEpubLayoutConfig, tTEpubChapter.GetResourceManager());
        this.layout_callback_.OnRelayout();
        nativeRelayout(this.instance_, tTEpubChapter.GetInstance(), this.config_.GetInstance(), TTEpubUtils.Px2Dp(f), TTEpubUtils.Px2Dp(f2), TTEpubUtils.Px2Dp(f3), i);
        this.layout_callback_.OnRelayoutFinished();
    }
}
