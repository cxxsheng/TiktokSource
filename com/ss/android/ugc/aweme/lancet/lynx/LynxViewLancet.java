package com.ss.android.ugc.aweme.lancet.lynx;

import X.C1250440iXH;
import com.lynx.tasm.TemplateData;
import java.util.Map;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes14.dex */
public class LynxViewLancet {
    public void onDetachedFromWindow() {
        C1250440iXH.LIZJ.removePageContainer(This.get());
        Origin.callVoid();
    }

    public void renderTemplateUrl(String str, Map<String, Object> map) {
        if (str != null) {
            C1250440iXH.LIZJ.getAndAddPageContainer(This.get()).loadNewUrl(str);
        }
        Origin.callVoid();
    }

    public void renderTemplateUrl(String str, String str2) {
        if (str != null) {
            C1250440iXH.LIZJ.getAndAddPageContainer(This.get()).loadNewUrl(str);
        }
        Origin.callVoid();
    }

    public void renderTemplateUrl(String str, TemplateData templateData) {
        if (str != null) {
            C1250440iXH.LIZJ.getAndAddPageContainer(This.get()).loadNewUrl(str);
        }
        Origin.callVoid();
    }

    public void renderTemplateWithBaseUrl(byte[] bArr, Map<String, Object> map, String str) {
        if (str != null) {
            C1250440iXH.LIZJ.getAndAddPageContainer(This.get()).loadNewUrl(str);
        }
        Origin.callVoid();
    }

    public void renderTemplateWithBaseUrl(byte[] bArr, String str, String str2) {
        if (str2 != null) {
            C1250440iXH.LIZJ.getAndAddPageContainer(This.get()).loadNewUrl(str2);
        }
        Origin.callVoid();
    }

    public void renderTemplateWithBaseUrl(byte[] bArr, TemplateData templateData, String str) {
        if (str != null) {
            C1250440iXH.LIZJ.getAndAddPageContainer(This.get()).loadNewUrl(str);
        }
        Origin.callVoid();
    }
}
