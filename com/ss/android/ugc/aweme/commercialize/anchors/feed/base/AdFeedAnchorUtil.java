package com.ss.android.ugc.aweme.commercialize.anchors.feed.base;

import android.net.Uri;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.enterprise.settings.EnterpriseAnchorRangeSetting;
import com.ss.android.ugc.aweme.feed.anchor.framework.service.ChildViewInfo;
import com.ss.android.ugc.aweme.poi.model.PoiAnchorInfoExtra;
import com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public final class AdFeedAnchorUtil {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZJ(int i) {
        return i == 10008 || i == 10016 || i == 10017 || i == 10023 || i == 10010 || i == 10021 || i == 10009 || i == 10018 || i == 10026 || i == 10022 || i == 10024;
    }

    public static boolean LIZIZ(String str) {
        String host;
        String host2;
        Uri uri = Uri.parse(str);
        String path = null;
        if (uri != null) {
            host = uri.getHost();
        } else {
            host = null;
        }
        if (!StringsKt__StringsJVMKt.equals("chatting", host, true)) {
            if (uri != null) {
                host2 = uri.getHost();
            } else {
                host2 = null;
            }
            if (!StringsKt__StringsJVMKt.equals("chat", host2, true)) {
                return false;
            }
        }
        if (uri != null) {
            path = uri.getPath();
        }
        if (StringsKt__StringsJVMKt.equals("/message", path, true)) {
            return true;
        }
        return false;
    }

    public static String LIZ(View anchorView) {
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        int id = anchorView.getId();
        if (id == ChildViewInfo.ICON.getId()) {
            return "icon";
        }
        if (id == ChildViewInfo.TITLE.getId()) {
            return MiPushMessage.KEY_TITLE;
        }
        if (id == ChildViewInfo.DESC.getId()) {
            return "desc";
        }
        if (id == ChildViewInfo.SUFFIX.getId()) {
            return "suffix";
        }
        if (id == ChildViewInfo.FUNCDESC.getId()) {
            return "func_button";
        }
        if (id == ChildViewInfo.SUBDESC.getId()) {
            return "second_text";
        }
        return "";
    }

    public static boolean LIZLLL(String str, PoiStruct poiStruct) {
        PoiExtJsonStruct poiExtJsonStruct;
        PoiAnchorInfoExtra poiAnchorInfoExtra;
        boolean zAreEqual = false;
        if (poiStruct != null && (poiExtJsonStruct = poiStruct.poiJsonStruct) != null && (poiAnchorInfoExtra = poiExtJsonStruct.getPoiAnchorInfoExtra()) != null && poiAnchorInfoExtra.getBizType() == 1) {
            return true;
        }
        if (str == null || str.length() == 0) {
            return false;
        }
        try {
            zAreEqual = Intrinsics.areEqual(new JSONObject(str).optString("params_for_special"), "enterprise");
            return zAreEqual;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.anc2.f.ba.adf2", "neeapent5tabexfsc", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return zAreEqual;
        }
    }

    public static String LJFF(int i, View anchorView, boolean z) {
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        if (EnterpriseAnchorRangeSetting.LIZ(i)) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            BtmItemBuilder btmItemBuilder = new BtmItemBuilder("c70244.d06802", Boolean.valueOf(z));
            btmItemBuilder.withView(anchorView);
            return btmSDK.createBtmId(btmItemBuilder.build());
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0191 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJ(android.content.Context r85, com.ss.android.ugc.aweme.feed.model.Aweme r86, boolean r87, java.lang.String r88, java.lang.String r89) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 690
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.anchors.feed.base.AdFeedAnchorUtil.LJ(android.content.Context, com.ss.android.ugc.aweme.feed.model.Aweme, boolean, java.lang.String, java.lang.String):boolean");
    }
}
