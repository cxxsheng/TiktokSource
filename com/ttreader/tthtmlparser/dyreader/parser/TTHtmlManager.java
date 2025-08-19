package com.ttreader.tthtmlparser.dyreader.parser;

import X.C21749519xS;
import X.C2222871BsY;
import com.GlobalProxyLancet;
import com.ttreader.tthtmlparser.dyreader.TTEpubLayoutConfig;
import com.ttreader.tthtmlparser.dyreader.TTEpubLayoutManager;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes43.dex */
public class TTHtmlManager {
    public final TTEpubLayoutManager.Config config_;
    public final long instance_;
    public final C2222871BsY resourceManager = new C2222871BsY();

    private native long nativeCreateHtmlManager(long j);

    private native byte[] nativeGetBlocks(long j);

    private native void nativeParseHtml(long j, byte[] bArr, byte[] bArr2);

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("TTHtmlParser");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("tttext");
    }

    public TTHtmlManager() {
        TTEpubLayoutManager.Config config = new TTEpubLayoutManager.Config();
        this.config_ = config;
        this.instance_ = nativeCreateHtmlManager(config.GetInstance());
    }

    public List<HtmlElement> getElements() throws IOException {
        ArrayList arrayList = new ArrayList();
        try {
            C21749519xS c21749519xS = new C21749519xS(new ByteArrayInputStream(nativeGetBlocks(this.instance_)));
            while (c21749519xS.available() > 0) {
                String strLIZ = c21749519xS.LIZ();
                int i = c21749519xS.readInt();
                int i2 = c21749519xS.readInt();
                int i3 = c21749519xS.readInt();
                int i4 = c21749519xS.readInt();
                arrayList.add(new HtmlElement(strLIZ, i, i2, i3, i4, i4 + c21749519xS.readInt()));
            }
        } catch (IOException unused) {
        }
        return arrayList;
    }

    public void updateConfig(TTEpubLayoutConfig tTEpubLayoutConfig) {
        this.config_.UpdateConfig(tTEpubLayoutConfig, this.resourceManager);
    }

    public void parseHtml(String str, String str2) {
        nativeParseHtml(this.instance_, str.getBytes(), str2.getBytes());
    }
}
