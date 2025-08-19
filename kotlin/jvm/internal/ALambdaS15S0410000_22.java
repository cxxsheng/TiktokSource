package kotlin.jvm.internal;

import X.C0HPG;
import X.C949280ahX;
import X.C950330ajE;
import X.C950530ajY;
import X.InterfaceC948580agP;
import android.content.Context;
import com.bytedance.android.dynamic.LiveDynamicActivity;
import com.bytedance.android.dynamic.LiveDynamicPageActionType;
import com.bytedance.android.dynamic.UtilsOpenKt;
import com.bytedance.android.dynamic.UtilsReportKt;
import com.bytedance.android.dynamic.model.HTSLiveLiveDynamicDetailsForAnchorData;
import com.bytedance.android.dynamic.model.HTSLiveLiveDynamicDetailsForAudienceData;
import com.bytedance.android.dynamic.utils.LiveBusinessService;
import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.android.livehostapi.business.depend.share.LiveWebShareParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.rts.foundation.Promise;
import com.relax.relaxframework.TapEvent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.anchor.framework.impl.LiveReserveAnchorImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes16.dex */
public class ALambdaS15S0410000_22 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public boolean z4;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS15S0410000_22 aLambdaS15S0410000_22, Object obj) {
        LiveDynamicPageActionType pageActionType = (LiveDynamicPageActionType) obj;
        Intrinsics.checkNotNullParameter(pageActionType, "pageActionType");
        if (aLambdaS15S0410000_22.z4) {
            return new Promise(new ALambdaS176S0400000_22((Ref.BooleanRef) aLambdaS15S0410000_22.l2, (Ref.BooleanRef) pageActionType, (LiveDynamicPageActionType) aLambdaS15S0410000_22.l0, (Function0<HTSLiveLiveDynamicDetailsForAnchorData>) aLambdaS15S0410000_22.l3, (C949280ahX) 0));
        }
        return new Promise(new ALambdaS176S0400000_22((Ref.BooleanRef) aLambdaS15S0410000_22.l2, (Ref.BooleanRef) pageActionType, (LiveDynamicPageActionType) aLambdaS15S0410000_22.l1, (Function0<HTSLiveLiveDynamicDetailsForAnchorData>) aLambdaS15S0410000_22.l3, (C949280ahX) 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS15S0410000_22 aLambdaS15S0410000_22, Object obj) {
        String enterMethod;
        String str;
        String anchorId;
        Intrinsics.checkNotNullParameter((TapEvent) obj, "<unused var>");
        if (((Boolean) ((Function0) aLambdaS15S0410000_22.l1).invoke()).booleanValue()) {
            Function1<String, Unit> function1 = UtilsOpenKt.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sslocal://webcast_redirect?entry=vs_payroom_manage");
            sb.append("&url_query=");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("&enter_from_merge=live_trend&live_type=&enter_method=direct_shoot&replay_right=");
            String str2 = (String) ((Function0) aLambdaS15S0410000_22.l3).invoke();
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            sb2.append(str2);
            sb2.append("&paid_live_create_rights=");
            String str4 = (String) ((Function0) aLambdaS15S0410000_22.l2).invoke();
            if (str4 == null) {
                str4 = "";
            }
            sb2.append(str4);
            sb.append(C0HPG.LIZ(StringBuilderCache.release(sb2)));
            function1.invoke(StringBuilderCache.release(sb));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("enter_from_merge", "live_trend");
            InterfaceC948580agP interfaceC948580agP = (InterfaceC948580agP) aLambdaS15S0410000_22.l0;
            if (interfaceC948580agP == null || (enterMethod = interfaceC948580agP.getEnterMethod()) == null) {
                enterMethod = "";
            }
            linkedHashMap.put("enter_method", enterMethod);
            InterfaceC948580agP interfaceC948580agP2 = (InterfaceC948580agP) aLambdaS15S0410000_22.l0;
            if (interfaceC948580agP2 != null && (anchorId = interfaceC948580agP2.getAnchorId()) != null) {
                str3 = anchorId;
            }
            linkedHashMap.put("anchor_id", str3);
            if (aLambdaS15S0410000_22.z4) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            linkedHashMap.put("is_anchor", str);
            UtilsReportKt.LIZ("livesdk_paidlive_activity_icon_click", linkedHashMap);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS15S0410000_22 aLambdaS15S0410000_22, Object obj) {
        Boolean boolLIZJ;
        User author;
        BaseResponse baseResponse = (BaseResponse) obj;
        if (baseResponse.status_code == 0) {
            Context context = ((VideoItemParams) aLambdaS15S0410000_22.l2).fragment.getContext();
            if (context != null) {
                LiveReserveAnchorImpl liveReserveAnchorImpl = (LiveReserveAnchorImpl) aLambdaS15S0410000_22.l3;
                Aweme aweme = (Aweme) aLambdaS15S0410000_22.l1;
                VideoItemParams videoItemParams = (VideoItemParams) aLambdaS15S0410000_22.l2;
                if (aweme != null) {
                    author = aweme.getAuthor();
                } else {
                    author = null;
                }
                boolLIZJ = liveReserveAnchorImpl.LIZJ(context, author, videoItemParams);
            } else {
                boolLIZJ = null;
            }
            ((LiveReserveAnchorImpl) aLambdaS15S0410000_22.l3).LIZLLL(1, (VideoItemParams) aLambdaS15S0410000_22.l2, false);
            if (aLambdaS15S0410000_22.z4) {
                ((LiveReserveAnchorImpl) aLambdaS15S0410000_22.l3).LJIL(!Intrinsics.areEqual(boolLIZJ, Boolean.TRUE) ? 1 : 0, (VideoItemParams) aLambdaS15S0410000_22.l2, (CommonAnchorBasicInfoStruct) aLambdaS15S0410000_22.l0);
            } else if (!Intrinsics.areEqual(boolLIZJ, Boolean.TRUE)) {
                DmtToast.makeNeutralToast(((VideoItemParams) aLambdaS15S0410000_22.l2).fragment.getContext(), R.string.__res_0x7f1151b0).show();
            }
            ((LiveReserveAnchorImpl) aLambdaS15S0410000_22.l3).LJIJ((VideoItemParams) aLambdaS15S0410000_22.l2, "livesdk_live_announce_card_click");
        } else {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), baseResponse.message, null, null, 0, false, null, false, 252, null);
        }
        ((LiveReserveAnchorImpl) aLambdaS15S0410000_22.l3).b = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS15S0410000_22 aLambdaS15S0410000_22, Object obj) {
        String anchorId;
        String secAnchorId;
        String userId;
        String anchorId2;
        String secAnchorId2;
        String userId2;
        String anchorId3;
        String secAnchorId3;
        String userId3;
        String anchorId4;
        String secAnchorId4;
        LiveDynamicActivity context;
        String str;
        String userId4;
        String anchorId5;
        Intrinsics.checkNotNullParameter((TapEvent) obj, "<unused var>");
        String str2 = "";
        if (aLambdaS15S0410000_22.z4) {
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("schema", "sslocal://webcast_redirect?entry=anchor_center&url_query=enter_from%3Dlive_trend"));
            Intrinsics.checkNotNull(mapMutableMapOf, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
            C950330ajE.LIZ(TypeIntrinsics.asMutableMap(mapMutableMapOf), AFLambdaS356S0000000_4.get$arr$(29));
            InterfaceC948580agP interfaceC948580agP = (InterfaceC948580agP) aLambdaS15S0410000_22.l3;
            if (interfaceC948580agP != null && (anchorId5 = interfaceC948580agP.getAnchorId()) != null) {
                str2 = anchorId5;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("anchor_id", str2);
            UtilsReportKt.LIZ("livesdk_live_trend_anchor_center_click", linkedHashMap);
        } else {
            ArrayList arrayList = new ArrayList();
            Map mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("mode", 5), TuplesKt.to("platform_id", "chat_merge"));
            Intrinsics.checkNotNull(mapMutableMapOf2, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
            arrayList.add(TypeIntrinsics.asMutableMap(mapMutableMapOf2));
            Map mapMutableMapOf3 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("mode", 5), TuplesKt.to("platform_id", "weixin"));
            Intrinsics.checkNotNull(mapMutableMapOf3, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
            arrayList.add(TypeIntrinsics.asMutableMap(mapMutableMapOf3));
            Map mapMutableMapOf4 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("mode", 5), TuplesKt.to("platform_id", "weixin_moments"));
            Intrinsics.checkNotNull(mapMutableMapOf4, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
            arrayList.add(TypeIntrinsics.asMutableMap(mapMutableMapOf4));
            Map mapMutableMapOf5 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("mode", 5), TuplesKt.to("platform_id", "qq"));
            Intrinsics.checkNotNull(mapMutableMapOf5, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
            arrayList.add(TypeIntrinsics.asMutableMap(mapMutableMapOf5));
            Map mapMutableMapOf6 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("mode", 5), TuplesKt.to("platform_id", "qzone"));
            Intrinsics.checkNotNull(mapMutableMapOf6, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
            arrayList.add(TypeIntrinsics.asMutableMap(mapMutableMapOf6));
            Map mapMutableMapOf7 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("mode", 5), TuplesKt.to("platform_id", "weibo"));
            Intrinsics.checkNotNull(mapMutableMapOf7, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
            arrayList.add(TypeIntrinsics.asMutableMap(mapMutableMapOf7));
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add("save_img_to_local");
            arrayList2.add("more");
            Pair[] pairArr = new Pair[15];
            pairArr[0] = TuplesKt.to("qr_code", 0);
            pairArr[1] = TuplesKt.to("is_live_share", Boolean.FALSE);
            pairArr[2] = TuplesKt.to("shareChannels", arrayList);
            pairArr[3] = TuplesKt.to("shareEntriesForbidList", arrayList2);
            pairArr[4] = TuplesKt.to("desc", "不开播的时候也能跟主播互动");
            StringBuilder sb = StringBuilderCache.get();
            sb.append('@');
            sb.append((String) ((Function0) aLambdaS15S0410000_22.l1).invoke());
            sb.append(" 的主播动态");
            pairArr[5] = TuplesKt.to(MiPushMessage.KEY_TITLE, StringBuilderCache.release(sb));
            pairArr[6] = TuplesKt.to("awe_type", "2601");
            pairArr[7] = TuplesKt.to("platform", "share_native");
            Pair[] pairArr2 = new Pair[5];
            pairArr2[0] = TuplesKt.to("object_id", 0);
            pairArr2[1] = TuplesKt.to("schema_type", 11);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("sslocal://webcast_redirect?entry=live_dynamic_share_transit&anchor_id=");
            InterfaceC948580agP interfaceC948580agP2 = (InterfaceC948580agP) aLambdaS15S0410000_22.l3;
            if (interfaceC948580agP2 == null || (anchorId = interfaceC948580agP2.getAnchorId()) == null) {
                anchorId = "";
            }
            sb2.append(anchorId);
            sb2.append("&sec_anchor_id=");
            InterfaceC948580agP interfaceC948580agP3 = (InterfaceC948580agP) aLambdaS15S0410000_22.l3;
            if (interfaceC948580agP3 == null || (secAnchorId = interfaceC948580agP3.getSecAnchorId()) == null) {
                secAnchorId = "";
            }
            sb2.append(secAnchorId);
            sb2.append("&enter_from_merge=live_cell_share&share_from_user_id=");
            InterfaceC948580agP interfaceC948580agP4 = (InterfaceC948580agP) aLambdaS15S0410000_22.l3;
            if (interfaceC948580agP4 == null || (userId = interfaceC948580agP4.getUserId()) == null) {
                userId = "";
            }
            sb2.append(userId);
            sb2.append("&enter_method=token");
            pairArr2[2] = TuplesKt.to("share_url", StringBuilderCache.release(sb2));
            pairArr2[3] = TuplesKt.to("share_scene", "anchor_live_dynamic");
            Pair[] pairArr3 = new Pair[7];
            pairArr3[0] = TuplesKt.to("aweme_id", "663138050");
            pairArr3[1] = TuplesKt.to("nick_name", ((Function0) aLambdaS15S0410000_22.l1).invoke());
            InterfaceC948580agP interfaceC948580agP5 = (InterfaceC948580agP) aLambdaS15S0410000_22.l3;
            if (interfaceC948580agP5 == null || (anchorId2 = interfaceC948580agP5.getAnchorId()) == null) {
                anchorId2 = "";
            }
            pairArr3[2] = TuplesKt.to("anchor_id", anchorId2);
            InterfaceC948580agP interfaceC948580agP6 = (InterfaceC948580agP) aLambdaS15S0410000_22.l3;
            if (interfaceC948580agP6 == null || (secAnchorId2 = interfaceC948580agP6.getSecAnchorId()) == null) {
                secAnchorId2 = "";
            }
            pairArr3[3] = TuplesKt.to("sec_anchor_id", secAnchorId2);
            pairArr3[4] = TuplesKt.to("enter_from_merge", "live_cell_share");
            InterfaceC948580agP interfaceC948580agP7 = (InterfaceC948580agP) aLambdaS15S0410000_22.l3;
            if (interfaceC948580agP7 == null || (userId2 = interfaceC948580agP7.getUserId()) == null) {
                userId2 = "";
            }
            pairArr3[5] = TuplesKt.to("share_from_user_id", userId2);
            pairArr3[6] = TuplesKt.to("enter_method", "token");
            Map mapMutableMapOf8 = MapsKt__MapsKt.mutableMapOf(pairArr3);
            Intrinsics.checkNotNull(mapMutableMapOf8, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
            pairArr2[4] = TuplesKt.to("extra_params", C950530ajY.LIZLLL(TypeIntrinsics.asMutableMap(mapMutableMapOf8)));
            Map mapMutableMapOf9 = MapsKt__MapsKt.mutableMapOf(pairArr2);
            Intrinsics.checkNotNull(mapMutableMapOf9, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
            pairArr[8] = TuplesKt.to("command_share_params", TypeIntrinsics.asMutableMap(mapMutableMapOf9));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("sslocal://webcast_redirect?entry=live_dynamic_share_transit&anchor_id=");
            InterfaceC948580agP interfaceC948580agP8 = (InterfaceC948580agP) aLambdaS15S0410000_22.l3;
            if (interfaceC948580agP8 == null || (anchorId3 = interfaceC948580agP8.getAnchorId()) == null) {
                anchorId3 = "";
            }
            sb3.append(anchorId3);
            sb3.append("&sec_anchor_id=");
            InterfaceC948580agP interfaceC948580agP9 = (InterfaceC948580agP) aLambdaS15S0410000_22.l3;
            if (interfaceC948580agP9 == null || (secAnchorId3 = interfaceC948580agP9.getSecAnchorId()) == null) {
                secAnchorId3 = "";
            }
            sb3.append(secAnchorId3);
            sb3.append("&enter_from_merge=live_cell_share&share_from_user_id=");
            InterfaceC948580agP interfaceC948580agP10 = (InterfaceC948580agP) aLambdaS15S0410000_22.l3;
            if (interfaceC948580agP10 == null || (userId3 = interfaceC948580agP10.getUserId()) == null) {
                userId3 = "";
            }
            sb3.append(userId3);
            sb3.append("&enter_method=token");
            pairArr[9] = TuplesKt.to("url", StringBuilderCache.release(sb3));
            pairArr[10] = TuplesKt.to("im_image_url", ((Function0) aLambdaS15S0410000_22.l0).invoke());
            pairArr[11] = TuplesKt.to("hideContacts", 0);
            pairArr[12] = TuplesKt.to("image", ((Function0) aLambdaS15S0410000_22.l0).invoke());
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("sslocal://webcast_redirect?entry=live_dynamic_share_transit&anchor_id=");
            InterfaceC948580agP interfaceC948580agP11 = (InterfaceC948580agP) aLambdaS15S0410000_22.l3;
            if (interfaceC948580agP11 == null || (anchorId4 = interfaceC948580agP11.getAnchorId()) == null) {
                anchorId4 = "";
            }
            sb4.append(anchorId4);
            sb4.append("&sec_anchor_id=");
            InterfaceC948580agP interfaceC948580agP12 = (InterfaceC948580agP) aLambdaS15S0410000_22.l3;
            if (interfaceC948580agP12 == null || (secAnchorId4 = interfaceC948580agP12.getSecAnchorId()) == null) {
                secAnchorId4 = "";
            }
            sb4.append(secAnchorId4);
            sb4.append("&enter_from_merge=live_cell_share&share_from_user_id=");
            InterfaceC948580agP interfaceC948580agP13 = (InterfaceC948580agP) aLambdaS15S0410000_22.l3;
            if (interfaceC948580agP13 != null && (userId4 = interfaceC948580agP13.getUserId()) != null) {
                str2 = userId4;
            }
            sb4.append(str2);
            sb4.append("&enter_method=live_share_link");
            pairArr[13] = TuplesKt.to("innerUrl", StringBuilderCache.release(sb4));
            pairArr[14] = TuplesKt.to("hideShareItems", 1);
            Map mapMutableMapOf10 = MapsKt__MapsKt.mutableMapOf(pairArr);
            Intrinsics.checkNotNull(mapMutableMapOf10, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
            Map mapAsMutableMap = TypeIntrinsics.asMutableMap(mapMutableMapOf10);
            InterfaceC948580agP interfaceC948580agP14 = (InterfaceC948580agP) aLambdaS15S0410000_22.l3;
            boolean z = aLambdaS15S0410000_22.z4;
            Function0 function0 = (Function0) aLambdaS15S0410000_22.l2;
            Object obj2 = JsonUtil.parse(String.valueOf(C950530ajY.LIZLLL(mapAsMutableMap)), LiveWebShareParams.class);
            Intrinsics.checkNotNull(obj2);
            LiveWebShareParams shareLiveParams = (LiveWebShareParams) obj2;
            if (interfaceC948580agP14 != null) {
                context = interfaceC948580agP14.getContext();
            } else {
                context = null;
            }
            Intrinsics.checkNotNull(context);
            ALambdaS48S0210000_22 aLambdaS48S0210000_22 = new ALambdaS48S0210000_22(z, (boolean) function0, (Function0<String>) interfaceC948580agP14, (InterfaceC948580agP) 2);
            Intrinsics.checkNotNullParameter(shareLiveParams, "shareLiveParams");
            Intrinsics.checkNotNull(context);
            LiveBusinessService.LJIIIIZZ(shareLiveParams, context, aLambdaS48S0210000_22);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            if (aLambdaS15S0410000_22.z4) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            linkedHashMap2.put("is_anchor", str);
            linkedHashMap2.put("discussion_volume", ((Function0) aLambdaS15S0410000_22.l2).invoke());
            UtilsReportKt.LIZIZ("livesdk_live_trend_page_share_click", linkedHashMap2, (InterfaceC948580agP) aLambdaS15S0410000_22.l3);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS15S0410000_22(boolean z, boolean z2, Ref.BooleanRef booleanRef, Function0<HTSLiveLiveDynamicDetailsForAnchorData> function0, C949280ahX c949280ahX, Function0<HTSLiveLiveDynamicDetailsForAudienceData> function02) {
        super(1);
        this.$t = function02;
        this.z4 = z;
        this.l2 = z2;
        this.l0 = booleanRef;
        this.l3 = function0;
        this.l1 = c949280ahX;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS15S0410000_22(boolean z, boolean z2, InterfaceC948580agP interfaceC948580agP, Function0<String> function0, Function0<String> function02, Function0<String> function03) {
        super(1);
        this.$t = function03;
        this.z4 = z;
        this.l3 = z2;
        this.l1 = interfaceC948580agP;
        this.l0 = function0;
        this.l2 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS15S0410000_22(Function0 function0, Function0<Boolean> function02, Function0<String> function03, Function0<String> function04, InterfaceC948580agP interfaceC948580agP, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l1 = function0;
        this.l3 = function02;
        this.l2 = function03;
        this.l0 = function04;
        this.z4 = interfaceC948580agP;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS15S0410000_22(VideoItemParams videoItemParams, LiveReserveAnchorImpl liveReserveAnchorImpl, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, boolean z, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l2 = videoItemParams;
        this.l3 = liveReserveAnchorImpl;
        this.l0 = commonAnchorBasicInfoStruct;
        this.z4 = z;
        this.l1 = aweme;
    }
}
