package com.ss.android.ugc.aweme.poi.anchor.poi.event;

import X.C1020003s3;
import X.C1489930olY;
import X.C160M;
import X.C16EJ;
import X.C207711169q;
import X.C207717169w;
import X.InterfaceC207680168l;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.event.tag.annotation.EventAssembler;
import com.bytedance.event.tag.annotation.EventParams;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.anchor.settings.PoiVideoSetting;
import com.ss.android.ugc.aweme.poi.mob.PoiMobUtilsV2;
import com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct;
import com.ss.android.ugc.aweme.poi.model.PoiItemAnchorInfo;
import com.ss.android.ugc.aweme.poi.model.PoiItemAnchorTag;
import com.ss.android.ugc.aweme.poi.model.PoiItemExtStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.utils.PoiMobConstants;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class AnchorEventBuilderV2 extends C16EJ {
    @Override // X.C16EJ
    public final boolean LIZ() {
        PoiVideoSetting.LIZ.getClass();
        return PoiVideoSetting.LIZ();
    }

    public final void LIZIZ(String str, InterfaceC207680168l interfaceC207680168l) {
        if (!C1020003s3.LIZIZ(str) && str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    interfaceC207680168l.put(next, jSONObject.get(next));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.p.ev.anc5", "ajpar", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    @EventAssembler(targets = {"show_poi_tag"})
    public final void anchorExpandSuffixInfo(InterfaceC207680168l event, C207717169w vm) {
        PoiItemAnchorTag suffix;
        boolean z;
        PoiExtJsonStruct poiExtJsonStruct;
        PoiItemExtStruct poiItemExtStruct;
        PoiItemAnchorInfo poiItemAnchorInfo;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(vm, "vm");
        PoiStruct poiStruct = vm.f11671m;
        String string = null;
        if (poiStruct != null && (poiExtJsonStruct = poiStruct.poiJsonStruct) != null && (poiItemExtStruct = poiExtJsonStruct.getPoiItemExtStruct()) != null && (poiItemAnchorInfo = poiItemExtStruct.getPoiItemAnchorInfo()) != null) {
            suffix = poiItemAnchorInfo.getSuffix();
            if (suffix != null) {
                string = Integer.valueOf(suffix.getType()).toString();
            }
        } else {
            suffix = null;
        }
        event.put(string);
        event.put("minor_tags", vm.fl1());
        if (suffix != null && suffix.getType() == 16) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            event.put("tag_type", "xindong_restaurant");
        } else {
            event.put("tag_type", "mini_app");
        }
    }

    @EventAssembler(targets = {"show_poi_tag"})
    public final Unit anchorExpandEvent(InterfaceC207680168l event, C207717169w vm) {
        String aid;
        String authorUid;
        String str;
        String requestId;
        String anchorContentJson;
        String backendTypeCode;
        PoiStruct poiAnchorStructV2;
        PoiStruct poiAnchorStructV22;
        PoiStruct poiAnchorStructV23;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(vm, "vm");
        Aweme aweme = vm.d;
        String str2 = vm.e;
        PoiItemAnchorInfo poiItemAnchorInfoEl1 = vm.el1();
        event.put("enter_from", str2);
        String str3 = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        event.put("group_id", aid);
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        event.put("author_id", authorUid);
        if (aweme == null || (poiAnchorStructV23 = aweme.getPoiAnchorStructV2()) == null || (str = poiAnchorStructV23.poiId) == null) {
            str = "";
        }
        event.put("poi_id", str);
        if (poiItemAnchorInfoEl1 == null || (requestId = poiItemAnchorInfoEl1.getRequestId()) == null) {
            requestId = "";
        }
        event.put("request_id", requestId);
        if (poiItemAnchorInfoEl1 == null || (anchorContentJson = poiItemAnchorInfoEl1.getAnchorContentJson()) == null) {
            anchorContentJson = "";
        }
        event.put("anchor_content_json", anchorContentJson);
        if (aweme == null || (poiAnchorStructV22 = aweme.getPoiAnchorStructV2()) == null || (backendTypeCode = poiAnchorStructV22.getBackendTypeCode()) == null) {
            backendTypeCode = "";
        }
        event.put("poi_backend_type", backendTypeCode);
        String str4 = ProfileManager.VERSION;
        event.put("is_new_anchor_frame", ProfileManager.VERSION);
        if (aweme != null && (poiAnchorStructV2 = aweme.getPoiAnchorStructV2()) != null) {
            String poiSubTitle = poiAnchorStructV2.getPoiSubTitle();
            if (poiSubTitle == null) {
                poiSubTitle = "";
            }
            poiAnchorStructV2.put("content_type", poiSubTitle);
            poiAnchorStructV2.put("poi_label_type", Integer.valueOf(poiAnchorStructV2.getPoiSubTitleType()));
            poiAnchorStructV2.put("is_important_poi", PoiMobConstants.LIZIZ(poiAnchorStructV2.getBackendTypeCode()));
            poiAnchorStructV2.put("poi_city", poiAnchorStructV2.getCityCode());
            if (!C160M.LIZJ(poiAnchorStructV2.getCityCode())) {
                str4 = "0";
            }
            poiAnchorStructV2.put("poi_device_samecity", str4);
            String typeCode = poiAnchorStructV2.getTypeCode();
            if (typeCode != null) {
                str3 = typeCode;
            }
            poiAnchorStructV2.put("poi_type", str3);
        }
        JSONObject jSONObject = vm.c;
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                event.put(next, jSONObject.optString(next));
            }
            return Unit.INSTANCE;
        }
        return null;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(52:0|2|(1:136)(52:6|(1:8)|9|(1:13)|14|(1:18)|19|(1:23)|24|(1:28)|29|(1:31)(1:135)|32|(1:34)(1:134)|35|(35:(0)(1:133)|57|(1:59)(1:130)|60|(1:129)(1:64)|65|(1:69)|70|(1:74)|75|(2:77|78)|79|(1:83)|84|(1:113)(1:90)|91|(1:93)(1:112)|94|(1:96)|97|(3:99|(4:103|(1:105)(1:111)|106|(5:179|138|139|(6:142|177|143|183|182|140)|181))|148)|175|149|(1:151)|152|(4:155|(1:190)(3:187|159|191)|188|153)|185|160|(1:162)|165|(1:169)|170|(1:172)|173|174)(5:41|(1:49)|50|(1:52)|53)|54|(1:56)(0)|57|(0)(0)|60|(2:62|129)(0)|65|(2:67|69)(0)|70|(2:72|74)(0)|75|(0)|79|(2:81|83)(0)|84|(2:86|113)(0)|91|(0)(0)|94|(0)|97|(0)|175|149|(0)|152|(1:153)|185|160|(0)|165|(2:167|169)|170|(0)|173|174)|137|9|(2:11|13)(0)|14|(2:16|18)(0)|19|(2:21|23)(0)|24|(2:26|28)(0)|29|(0)(0)|32|(0)(0)|35|(3:37|39|(0)(2:54|(0)(0)))(0)|57|(0)(0)|60|(0)(0)|65|(0)(0)|70|(0)(0)|75|(0)|79|(0)(0)|84|(0)(0)|91|(0)(0)|94|(0)|97|(0)|175|149|(0)|152|(1:153)|185|160|(0)|165|(0)|170|(0)|173|174) */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x027e, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x027f, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, "c.s.a.u.aw.p.an.p.ev.anc5", "fil1mparv2", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0238 A[Catch: Exception -> 0x027e, TryCatch #0 {Exception -> 0x027e, blocks: (B:149:0x0225, B:151:0x0238, B:152:0x023a, B:153:0x0242, B:155:0x0248, B:157:0x0260, B:159:0x0268, B:160:0x026c, B:162:0x0274), top: B:175:0x0225 }] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0248 A[Catch: Exception -> 0x027e, TryCatch #0 {Exception -> 0x027e, blocks: (B:149:0x0225, B:151:0x0238, B:152:0x023a, B:153:0x0242, B:155:0x0248, B:157:0x0260, B:159:0x0268, B:160:0x026c, B:162:0x0274), top: B:175:0x0225 }] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0274 A[Catch: Exception -> 0x027e, TRY_LEAVE, TryCatch #0 {Exception -> 0x027e, blocks: (B:149:0x0225, B:151:0x0238, B:152:0x023a, B:153:0x0242, B:155:0x0248, B:157:0x0260, B:159:0x0268, B:160:0x026c, B:162:0x0274), top: B:175:0x0225 }] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x016a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(X.InterfaceC207680168l r17, com.ss.android.ugc.aweme.feed.model.Aweme r18, com.ss.android.ugc.aweme.poi.model.PoiStruct r19, java.lang.String r20, org.json.JSONObject r21) {
        /*
            Method dump skipped, instructions count: 710
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.anchor.poi.event.AnchorEventBuilderV2.LIZJ(X.168l, com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.poi.model.PoiStruct, java.lang.String, org.json.JSONObject):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01f9 A[Catch: all -> 0x0208, TryCatch #2 {all -> 0x0208, blocks: (B:76:0x017c, B:78:0x0188, B:80:0x018e, B:81:0x0196, B:83:0x019c, B:85:0x01b2, B:87:0x01b8, B:89:0x01be, B:90:0x01c4, B:92:0x01c8, B:94:0x01cc, B:96:0x01d4, B:98:0x01da, B:100:0x01e0, B:102:0x01f9, B:103:0x01ff, B:104:0x0204), top: B:117:0x017c }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01b0  */
    @com.bytedance.event.tag.annotation.EventAssembler(targets = {"life_anchor_entrance_click", "life_anchor_entrance_show", "life_anchor_entrance_new_icon_show", "life_anchor_with_card_entrance_show", "anchor_entrance_show", "anchor_entrance_click", "general_show", "general_click"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void build(X.InterfaceC207680168l r19, @com.bytedance.event.tag.annotation.EventParams(name = "poi_view_model") com.ss.android.ugc.aweme.poi.anchor.v2.poi.PoiViewModelV2 r20, @com.bytedance.event.tag.annotation.EventParams(name = "poi_event_helper") X.C1029710cnG r21, @com.bytedance.event.tag.annotation.EventParams(name = "is_anchor_icon_change", optional = true) java.lang.Integer r22, @com.bytedance.event.tag.annotation.EventParams(name = "icon_click_area", optional = true) java.lang.String r23, @com.bytedance.event.tag.annotation.EventParams(name = "anchor_frame", optional = true) java.lang.String r24, @com.bytedance.event.tag.annotation.EventParams(name = "life_mall_deps", optional = true) X.C0CW3 r25) {
        /*
            Method dump skipped, instructions count: 574
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.anchor.poi.event.AnchorEventBuilderV2.build(X.168l, com.ss.android.ugc.aweme.poi.anchor.v2.poi.PoiViewModelV2, X.0cnG, java.lang.Integer, java.lang.String, java.lang.String, X.0CW3):void");
    }

    @EventAssembler(targets = {"life_anchor_entrance_click", "life_anchor_entrance_show", "life_anchor_entrance_new_icon_show", "general_show", "general_click"})
    public final void build(InterfaceC207680168l event, @EventParams(name = "poi_view_model") C207711169q vm, @EventParams(name = "show_from", optional = true) String str, @EventParams(name = "is_from_image_slide", optional = true) Boolean bool, @EventParams(name = "is_anchor_icon_change", optional = true) Integer num, @EventParams(name = "icon_click_area", optional = true) String str2, @EventParams(name = "is_from_feed_label", optional = true) String str3, @EventParams(name = "anchor_frame", optional = true) String str4) {
        Unit unit;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(vm, "vm");
        Aweme aweme = vm.d;
        if (aweme == null) {
            return;
        }
        String str5 = vm.e;
        JSONObject jSONObject = vm.b;
        if (str != null) {
            event.put("show_from", str);
        }
        if (str3 != null) {
            event.put("is_from_feed_label", str3);
            if (Intrinsics.areEqual(str3, ProfileManager.VERSION)) {
                event.put("enter_method", "click_label");
            }
        }
        if (str4 != null) {
            event.put("anchor_frame", str4);
        }
        if (num != null) {
            try {
                event.put("is_anchor_icon_change", Integer.valueOf(num.intValue()));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.an.p.ev.anc5", "bu", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        if (str2 == null) {
            unit = null;
        } else {
            event.put("icon_click_area", str2);
            unit = Unit.INSTANCE;
        }
        Result.m1866constructorimpl(unit);
        LIZJ(event, aweme, aweme.getPoiAnchorStructV2(), str5, jSONObject);
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            event.put("enter_method", "from_pic_detail");
        }
        PoiMobUtilsV2.LIZIZ(new C1489930olY(aweme), event, true);
        ALog.d("AnchorEventBuilder", "event:" + event.getName() + ", content:" + event.toJson());
    }
}
