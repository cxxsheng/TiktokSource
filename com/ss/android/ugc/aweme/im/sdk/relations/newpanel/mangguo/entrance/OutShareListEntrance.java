package com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.entrance;

import X.C0CXI;
import X.C1840170xsS;
import X.C1843720xyB;
import X.C1866710yZG;
import X.C559630LqQ;
import X.InterfaceC1838970xqW;
import X.InterfaceC1842370xw0;
import X.InterfaceC1843730xyC;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.utils.UnitExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABMangoOutShareInfoSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABMangoOutShareSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.OutShareBehaviorInfoData;
import com.ss.android.ugc.aweme.im.service.model.ContactParams;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationEntrance;
import com.ss.android.ugc.aweme.im.service.model.mango.MangoShareOutInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS259S0300000_36;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class OutShareListEntrance extends EnterRelationEntrance {
    public InterfaceC1838970xqW callback;
    public boolean hasMobShow;
    public final Boolean isIncentive;
    public final MangoShareOutInfo outShareInfo;
    public final InterfaceC1843730xyC outShareInterceptor;
    public final Function0<Unit> shareSuccessCallback;
    public final JsEventSubscriber subscribe;

    public final boolean getHasMobShow() {
        return this.hasMobShow;
    }

    public final MangoShareOutInfo getOutShareInfo() {
        return this.outShareInfo;
    }

    public final InterfaceC1843730xyC getOutShareInterceptor() {
        return this.outShareInterceptor;
    }

    public final Function0<Unit> getShareSuccessCallback() {
        return this.shareSuccessCallback;
    }

    public final JsEventSubscriber getSubscribe() {
        return this.subscribe;
    }

    public final Boolean isIncentive() {
        return this.isIncentive;
    }

    public final void dismiss() {
        EventCenter.unregisterJsEventSubscriber("ugSharePopupResult", this.subscribe);
    }

    public final void show() {
        EventCenter.registerJsEventSubscriber("ugSharePopupResult", this.subscribe);
    }

    public final void setHasMobShow(boolean z) {
        this.hasMobShow = z;
    }

    public final void mobChannelClick(int i, InterfaceC1838970xqW interfaceC1838970xqW) {
        Object objEmptyMap;
        String str;
        C1840170xsS pageData;
        ContactParams contactParams;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (interfaceC1838970xqW == null || (pageData = interfaceC1838970xqW.getPageData()) == null || (contactParams = pageData.LIZ.r) == null || (objEmptyMap = contactParams.LJIIJJI) == null) {
            objEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        linkedHashMap.putAll(objEmptyMap);
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        str = "";
                    } else {
                        str = "face_to_face";
                    }
                } else {
                    str = "copy";
                }
            } else {
                str = "qq";
            }
        } else {
            str = "wechat";
        }
        linkedHashMap.put("click_area", str);
        C1866710yZG.LJFF("ug_share_page_click", linkedHashMap);
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.EnterRelationEntrance
    public View getContentView(Context context, InterfaceC1838970xqW interfaceC1838970xqW) {
        String activityType;
        String activityType2;
        Intrinsics.checkNotNullParameter(context, "context");
        OutShareBehaviorInfoData outShareBehaviorInfoData = ABMangoOutShareInfoSetting.LIZ;
        MangoShareOutInfo mangoShareOutInfo = this.outShareInfo;
        if (mangoShareOutInfo != null) {
            activityType = mangoShareOutInfo.getActivityType();
        } else {
            activityType = null;
        }
        if (ABMangoOutShareInfoSetting.LIZ(activityType) == null) {
            IMModuleTag iMModuleTag = IMModuleTag.MANGO_CONTACT;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("outShare  activityType = ");
            MangoShareOutInfo mangoShareOutInfo2 = this.outShareInfo;
            if (mangoShareOutInfo2 != null) {
                activityType2 = mangoShareOutInfo2.getActivityType();
            } else {
                activityType2 = null;
            }
            sb.append(activityType2);
            sb.append(" no behavior");
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return null;
        }
        InterfaceC1842370xw0 gold = PlatformAbility.LIZIZ.getGold();
        C0CXI c0cxi = ABMangoOutShareSetting.LIZ;
        ArrayList arrayList = new ArrayList();
        List<C1843720xyB> listLIZIZ = ((C0CXI) ABMangoOutShareSetting.LIZIZ.getValue()).LIZIZ();
        if (listLIZIZ != null) {
            for (C1843720xyB c1843720xyB : listLIZIZ) {
                if (c1843720xyB.LIZ() != null && !TextUtils.isEmpty(c1843720xyB.LIZ())) {
                    arrayList.add(c1843720xyB.LIZ());
                }
            }
        }
        View viewLIZ = gold.LIZ(context, (String[]) arrayList.toArray(new String[0]), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.transparent)), new ALambdaS259S0300000_36(context, this, interfaceC1838970xqW, 14));
        if (viewLIZ != null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.topMargin = UnitExtKt.LIZIZ(16);
            layoutParams.bottomMargin = UnitExtKt.LIZIZ(24);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZ, layoutParams);
        }
        if (!this.hasMobShow) {
            this.hasMobShow = true;
            Map<String, String> mobExt = getMobExt();
            if (mobExt == null) {
                mobExt = MapsKt__MapsKt.emptyMap();
            }
            C1866710yZG.LJFF("ug_share_channel_list_show", mobExt);
        }
        return viewLIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x021b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void outShare(int r22, java.lang.String r23, java.lang.String r24) {
        /*
            Method dump skipped, instructions count: 551
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.entrance.OutShareListEntrance.outShare(int, java.lang.String, java.lang.String):void");
    }

    public final String LIZ(int i, String str, String str2, String str3) throws JSONException {
        String activityType;
        String activityId;
        String strEncode;
        HashMap<String, String> linkedHashMap;
        String str4;
        try {
            JSONObject jSONObject = new JSONObject();
            MangoShareOutInfo mangoShareOutInfo = this.outShareInfo;
            String str5 = "";
            if (mangoShareOutInfo == null || (activityType = mangoShareOutInfo.getActivityType()) == null) {
                activityType = "";
            }
            jSONObject.put("activity_type", activityType);
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("activity_id", str);
            } else {
                MangoShareOutInfo mangoShareOutInfo2 = this.outShareInfo;
                if (mangoShareOutInfo2 == null || (activityId = mangoShareOutInfo2.getActivityId()) == null) {
                    activityId = "";
                }
                jSONObject.put("activity_id", activityId);
            }
            jSONObject.put("share_sec_uid", PlatformAbility.LIZIZ.getAccount().getCurSecUserId());
            if (TextUtils.isEmpty(str2)) {
                MangoShareOutInfo mangoShareOutInfo3 = this.outShareInfo;
                if (mangoShareOutInfo3 != null) {
                    str2 = mangoShareOutInfo3.getSchema();
                } else {
                    str2 = null;
                }
            }
            if (TextUtils.isEmpty(str2)) {
                strEncode = "";
            } else {
                strEncode = URLEncoder.encode(str2);
                strEncode.toString();
            }
            jSONObject.put("schema", strEncode);
            MangoShareOutInfo mangoShareOutInfo4 = this.outShareInfo;
            if (mangoShareOutInfo4 == null || (linkedHashMap = mangoShareOutInfo4.getExt()) == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            if (i != 0) {
                if (i != 1) {
                    if (i != 3) {
                        if (i != 4) {
                            str4 = "";
                        } else {
                            str4 = "face_to_face";
                        }
                    } else {
                        str4 = "copy";
                    }
                } else {
                    str4 = "qq";
                }
            } else {
                str4 = "wechat";
            }
            linkedHashMap.put("reflow_channel", str4);
            String strEncode2 = URLEncoder.encode(FormatExtensionKtKt.toJSONString(linkedHashMap));
            if (strEncode2 != null) {
                str5 = strEncode2;
            }
            jSONObject.put("ext", str5);
            if (!TextUtils.isEmpty(str3)) {
                jSONObject.put(Scene.SCENE_SERVICE, str3);
            }
            jSONObject.put("device_platform", "android");
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.new24.man3.ent.out10", "buex", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
            return null;
        }
    }

    public OutShareListEntrance(MangoShareOutInfo mangoShareOutInfo, InterfaceC1843730xyC interfaceC1843730xyC, Boolean bool, final Map<String, String> map, Function0<Unit> function0) {
        super(map, null);
        this.outShareInfo = mangoShareOutInfo;
        this.outShareInterceptor = interfaceC1843730xyC;
        this.isIncentive = bool;
        this.shareSuccessCallback = function0;
        this.subscribe = new JsEventSubscriber() { // from class: X.0xsU
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Integer numValueOf;
                Object objEmptyMap;
                C1840170xsS pageData;
                ContactParams contactParams;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                if (params != null && (numValueOf = Integer.valueOf(params.getInt("code"))) != null && numValueOf.intValue() == 1) {
                    Function0<Unit> shareSuccessCallback = this.a.getShareSuccessCallback();
                    if (shareSuccessCallback != null) {
                        shareSuccessCallback.invoke();
                    }
                    if (Intrinsics.areEqual(this.a.isIncentive(), Boolean.TRUE)) {
                        C1866710yZG.LJFF("ug_share_success", map);
                        return;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    InterfaceC1838970xqW interfaceC1838970xqW = this.a.callback;
                    if (interfaceC1838970xqW == null || (pageData = interfaceC1838970xqW.getPageData()) == null || (contactParams = pageData.LIZ.r) == null || (objEmptyMap = contactParams.LJIIJJI) == null) {
                        objEmptyMap = MapsKt__MapsKt.emptyMap();
                    }
                    linkedHashMap.putAll(objEmptyMap);
                    C1866710yZG.LJFF("ug_share_success", linkedHashMap);
                }
            }
        };
    }
}
