package com.ss.android.ugc.aweme.lancet.lynx;

import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.LynxLoadMeta;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.TemplateData;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import java.util.Map;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes46.dex */
public class LynxTeenSecLancet {
    public static void printLog(String str) {
    }

    public void loadTemplate(LynxLoadMeta lynxLoadMeta) {
        Origin.callVoid();
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil uIActionUtil = UIActionUtil.INSTANCE;
            String url = lynxLoadMeta.getUrl();
            LynxView lynxView = (LynxView) This.get();
            uIActionUtil.getClass();
            UIActionUtil.LIZJ(lynxView, url);
        }
    }

    public void renderSSRUrl(String str, Map<String, Object> map) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderSSRUrl: ");
        sb.append(str);
        printLog(StringBuilderCache.release(sb));
        if (!TeenInnerServiceProxy.INSTANCE.LIZ(str, "renderSSRUrl")) {
            Origin.callVoid();
        }
    }

    public void renderTemplateUrl(String str, Map<String, Object> map) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderTemplateUrl3: ");
        sb.append(str);
        printLog(StringBuilderCache.release(sb));
        if (!TeenInnerServiceProxy.INSTANCE.LIZ(str, "renderTemplateUrl3")) {
            Origin.callVoid();
        }
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil uIActionUtil = UIActionUtil.INSTANCE;
            LynxView lynxView = (LynxView) This.get();
            uIActionUtil.getClass();
            UIActionUtil.LIZJ(lynxView, str);
        }
    }

    public void renderTemplate(byte[] bArr, Map<String, Object> map) {
        LynxView lynxView = (LynxView) This.get();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderTemplate1: ");
        sb.append(lynxView.getTemplateUrl());
        printLog(StringBuilderCache.release(sb));
        if (!TeenInnerServiceProxy.INSTANCE.LIZ(lynxView.getTemplateUrl(), "renderTemplate1")) {
            Origin.callVoid();
        }
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil uIActionUtil = UIActionUtil.INSTANCE;
            String templateUrl = lynxView.getTemplateUrl();
            LynxView lynxView2 = (LynxView) This.get();
            uIActionUtil.getClass();
            UIActionUtil.LIZJ(lynxView2, templateUrl);
        }
    }

    public void renderTemplateUrl(String str, TemplateData templateData) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderTemplateUrl1: ");
        sb.append(str);
        printLog(StringBuilderCache.release(sb));
        if (!TeenInnerServiceProxy.INSTANCE.LIZ(str, "renderTemplateUrl1")) {
            Origin.callVoid();
        }
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil uIActionUtil = UIActionUtil.INSTANCE;
            LynxView lynxView = (LynxView) This.get();
            uIActionUtil.getClass();
            UIActionUtil.LIZJ(lynxView, str);
        }
    }

    public void renderTemplate(byte[] bArr, TemplateData templateData) {
        LynxView lynxView = (LynxView) This.get();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderTemplate2: ");
        sb.append(lynxView.getTemplateUrl());
        printLog(StringBuilderCache.release(sb));
        if (!TeenInnerServiceProxy.INSTANCE.LIZ(lynxView.getTemplateUrl(), "renderTemplate2")) {
            Origin.callVoid();
        }
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil uIActionUtil = UIActionUtil.INSTANCE;
            String templateUrl = lynxView.getTemplateUrl();
            LynxView lynxView2 = (LynxView) This.get();
            uIActionUtil.getClass();
            UIActionUtil.LIZJ(lynxView2, templateUrl);
        }
    }

    public void renderTemplateUrl(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderTemplateUrl2: ");
        sb.append(str);
        printLog(StringBuilderCache.release(sb));
        if (!TeenInnerServiceProxy.INSTANCE.LIZ(str, "renderTemplateUrl2")) {
            Origin.callVoid();
        }
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil uIActionUtil = UIActionUtil.INSTANCE;
            LynxView lynxView = (LynxView) This.get();
            uIActionUtil.getClass();
            UIActionUtil.LIZJ(lynxView, str);
        }
    }

    public void renderSSR(byte[] bArr, String str, Map<String, Object> map) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderSSR: ");
        sb.append(str);
        printLog(StringBuilderCache.release(sb));
        if (!TeenInnerServiceProxy.INSTANCE.LIZ(str, "renderSSR")) {
            Origin.callVoid();
        }
    }

    public void renderTemplateBundle(TemplateBundle templateBundle, TemplateData templateData, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderTemplateBundle: ");
        sb.append(str);
        printLog(StringBuilderCache.release(sb));
        if (!TeenInnerServiceProxy.INSTANCE.LIZ(str, "renderTemplateBundle")) {
            Origin.callVoid();
        }
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil uIActionUtil = UIActionUtil.INSTANCE;
            LynxView lynxView = (LynxView) This.get();
            uIActionUtil.getClass();
            UIActionUtil.LIZJ(lynxView, str);
        }
    }

    public void renderTemplateWithBaseUrl(byte[] bArr, Map<String, Object> map, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderTemplateWithBaseUrl2: ");
        sb.append(str);
        printLog(StringBuilderCache.release(sb));
        if (!TeenInnerServiceProxy.INSTANCE.LIZ(str, "renderTemplateWithBaseUrl2")) {
            Origin.callVoid();
        }
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil uIActionUtil = UIActionUtil.INSTANCE;
            LynxView lynxView = (LynxView) This.get();
            uIActionUtil.getClass();
            UIActionUtil.LIZJ(lynxView, str);
        }
    }

    public void renderTemplateWithBaseUrl(byte[] bArr, String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderTemplateWithBaseUrl3: ");
        sb.append(str2);
        printLog(StringBuilderCache.release(sb));
        if (!TeenInnerServiceProxy.INSTANCE.LIZ(str2, "renderTemplateWithBaseUrl3")) {
            Origin.callVoid();
        }
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil uIActionUtil = UIActionUtil.INSTANCE;
            LynxView lynxView = (LynxView) This.get();
            uIActionUtil.getClass();
            UIActionUtil.LIZJ(lynxView, str2);
        }
    }

    public void renderTemplateWithBaseUrl(byte[] bArr, TemplateData templateData, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderTemplateWithBaseUrl1: ");
        sb.append(str);
        printLog(StringBuilderCache.release(sb));
        if (!TeenInnerServiceProxy.INSTANCE.LIZ(str, "renderTemplateWithBaseUrl1")) {
            Origin.callVoid();
        }
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil uIActionUtil = UIActionUtil.INSTANCE;
            LynxView lynxView = (LynxView) This.get();
            uIActionUtil.getClass();
            UIActionUtil.LIZJ(lynxView, str);
        }
    }
}
