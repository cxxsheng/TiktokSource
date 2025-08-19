package kotlin.jvm.internal;

import X.C021S;
import X.C1002590c5W;
import X.C1530330poi;
import X.C787880Uoh;
import X.C984700bcf;
import X.C997300bwz;
import X.C997450bxE;
import X.InterfaceC980900bWX;
import X.InterfaceC994440bsN;
import android.net.Uri;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2DiamondPresenter;
import com.ss.android.ugc.aweme.bizmodule.common.detail.NearbyInnerPageUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.GrouponTransStruct;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.sticker.chunk.GenericEffectChunkRequestHandler;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public class ALambdaS13S1210000_23 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;
    public boolean z3;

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

    /* JADX WARN: Removed duplicated region for block: B:10:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS13S1210000_23 r4, java.lang.Object r5) {
        /*
            X.0blC r5 = (X.C989990blC) r5
            java.lang.String r0 = "$this$build"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.ss.android.ugc.aweme.basic.experiment.RefactorConfig r0 = X.C990340bll.LIZ
            java.lang.Object r1 = r4.l1
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r1 = (com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType) r1
            java.lang.String r0 = "pageType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            boolean r0 = X.C990340bll.LIZLLL(r1)
            if (r0 == 0) goto L4c
            com.ss.android.ugc.aweme.basic.experiment.RefactorConfig r0 = X.C990340bll.LIZ
            com.ss.android.ugc.aweme.basic.experiment.PreDecodeConfig r0 = r0.getPreDecodeConfig()
            if (r0 == 0) goto L4c
            boolean r1 = r0.getEnable()
            r0 = 1
            if (r1 != r0) goto L4c
        L27:
            r5.LIZIZ = r0
            java.lang.Object r1 = r4.l2
            com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2DiamondPresenter r1 = (com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2DiamondPresenter) r1
            X.0bhY r0 = r1.x
            r5.LIZ(r0)
            X.0blD r0 = new X.0blD
            r0.<init>(r1)
            r5.LIZ(r0)
            X.0blG r3 = new X.0blG
            java.lang.Object r2 = r4.l2
            com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2DiamondPresenter r2 = (com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2DiamondPresenter) r2
            boolean r1 = r4.z3
            java.lang.String r0 = r4.s0
            r3.<init>()
            r5.LIZJ = r3
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L4c:
            r0 = 0
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS13S1210000_23.invoke$2(kotlin.jvm.internal.ALambdaS13S1210000_23, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS13S1210000_23 aLambdaS13S1210000_23, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status_code", !aLambdaS13S1210000_23.z3 ? 1 : 0);
        if (aLambdaS13S1210000_23.z3) {
            GenericEffectChunkRequestHandler genericEffectChunkRequestHandler = (GenericEffectChunkRequestHandler) aLambdaS13S1210000_23.l2;
            creativeMobEvent.appendParam("first_duration", genericEffectChunkRequestHandler.LIZLLL - genericEffectChunkRequestHandler.LIZJ);
            creativeMobEvent.appendParam("last_duration", System.currentTimeMillis() - ((GenericEffectChunkRequestHandler) aLambdaS13S1210000_23.l2).LIZJ);
        }
        Integer num = (Integer) aLambdaS13S1210000_23.l1;
        if (num != null) {
            num.intValue();
            creativeMobEvent.appendParam("error_code", num.intValue());
        }
        String str = aLambdaS13S1210000_23.s0;
        if (str != null) {
            creativeMobEvent.appendParam("error_msg", str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS13S1210000_23 aLambdaS13S1210000_23, Object obj) {
        JSONObject item = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        String strOptString = item.optString("keyPaths");
        String strOptString2 = item.optString("type");
        AhaUtil.Companion.getClass();
        Json json = Json.INSTANCE;
        String[] strArr = (String[]) GsonProtectorUtils.fromJson(json.getGson(), strOptString, String[].class);
        if (strArr == null) {
            strArr = null;
        }
        String[] strArr2 = (String[]) GsonProtectorUtils.fromJson(json.getGson(), item.optString("urls"), String[].class);
        if (strArr2 == null) {
            strArr2 = null;
        }
        if (strArr != null) {
            JSONObject jSONObject = (JSONObject) aLambdaS13S1210000_23.l1;
            JSONArray jSONArray = (JSONArray) aLambdaS13S1210000_23.l2;
            String str = aLambdaS13S1210000_23.s0;
            boolean z = aLambdaS13S1210000_23.z3;
            for (String str2 : strArr) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{"."}, false, 0, 6, (Object) null);
                if (listSplit$default != null && !listSplit$default.isEmpty() && !listSplit$default.isEmpty() && jSONObject != null) {
                    Iterator it = listSplit$default.iterator();
                    Object objLIZIZ = jSONObject;
                    while (true) {
                        if (it.hasNext()) {
                            String str3 = (String) it.next();
                            if (str3.length() == 0 || (objLIZIZ = C1530330poi.LIZIZ(objLIZIZ, str3)) != null) {
                            }
                        } else {
                            String strValueOf = String.valueOf(objLIZIZ);
                            if (strValueOf.length() != 0 && Uri.parse(strValueOf).isHierarchical() && strValueOf.length() != 0) {
                                Intrinsics.checkNotNull(strOptString2);
                                JSONObject jSONObjectLJI = C1530330poi.LJI(strValueOf, strOptString2, item);
                                if (jSONObjectLJI != null) {
                                    jSONObjectLJI.remove("keyPaths");
                                    jSONArray.put(jSONObjectLJI);
                                    if (TextUtils.equals(strOptString2, "dynamicComponent")) {
                                        C1530330poi.LIZLLL(str, strValueOf, z, jSONObject);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (strArr2 != null) {
            JSONArray jSONArray2 = (JSONArray) aLambdaS13S1210000_23.l2;
            String str4 = aLambdaS13S1210000_23.s0;
            JSONObject jSONObject2 = (JSONObject) aLambdaS13S1210000_23.l1;
            boolean z2 = aLambdaS13S1210000_23.z3;
            for (String str5 : strArr2) {
                Intrinsics.checkNotNull(strOptString2);
                JSONObject jSONObjectLJI2 = C1530330poi.LJI(str5, strOptString2, item);
                if (jSONObjectLJI2 != null) {
                    jSONObjectLJI2.remove("urls");
                    jSONArray2.put(jSONObjectLJI2);
                    if (TextUtils.equals(strOptString2, "dynamicComponent")) {
                        C1530330poi.LIZLLL(str4, str5, z2, jSONObject2);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS13S1210000_23 aLambdaS13S1210000_23, Object obj) throws JSONException {
        String strLIZIZ;
        Map<String, String> mapJe;
        String requestId;
        String requestId2;
        String requestId3;
        String str;
        int i;
        String str2;
        Room roomLIZ;
        GrouponTransStruct grouponTransStruct;
        String strLIZJ;
        String strLIZJ2;
        InterfaceC980900bWX interfaceC980900bWXLIZIZ;
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC994440bsN interfaceC994440bsNLIZIZ = C1002590c5W.LIZIZ(it);
        String str3 = "";
        if (interfaceC994440bsNLIZIZ.LIZ()) {
            strLIZIZ = C997300bwz.LIZIZ(it);
        } else if (!interfaceC994440bsNLIZIZ.isFullScreen()) {
            strLIZIZ = "";
        } else {
            strLIZIZ = "full";
        }
        LifecycleOwner lifecycleOwnerLIZ = C787880Uoh.LIZ(it);
        Boolean boolValueOf = null;
        if (lifecycleOwnerLIZ != null && (interfaceC980900bWXLIZIZ = C984700bcf.LIZIZ.LIZIZ(lifecycleOwnerLIZ)) != null) {
            mapJe = interfaceC980900bWXLIZIZ.Je();
        } else {
            mapJe = null;
        }
        Aweme awemeById = (Aweme) aLambdaS13S1210000_23.l2;
        if (awemeById == null) {
            awemeById = AwemeService.LJIJI().getAwemeById(aLambdaS13S1210000_23.s0);
        }
        JSONObject jSONObject = new JSONObject();
        boolean z = aLambdaS13S1210000_23.z3;
        Aweme aweme = (Aweme) aLambdaS13S1210000_23.l2;
        jSONObject.put("life_homepage_fresh_type", strLIZIZ);
        C021S.LJFF(jSONObject, mapJe);
        if (awemeById == null || (requestId = awemeById.getRequestId()) == null) {
            requestId = "";
        }
        jSONObject.put("initial_video_req_id", requestId);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("life_homepage_fresh_type", strLIZIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addLiveMobExtraInNearby: ");
        if (awemeById != null) {
            boolValueOf = Boolean.valueOf(awemeById.isNearbyFullFeed);
        }
        sb.append(boolValueOf);
        StringBuilderCache.release(sb);
        if (C997450bxE.LIZ) {
            Aweme aweme2 = NearbyInnerPageUtils.LIZ;
            if (aweme2 != null) {
                if (aweme2.nearbyIsRight) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                jSONObject2.put("is_right", str2);
                jSONObject2.put("outer_card_id", aweme2.nearbyOuterCardId);
                jSONObject2.put("outer_card_order", aweme2.nearbyOuterCardOrder);
                jSONObject2.put("initial_group_id", aweme2.getAid());
                jSONObject2.put("initial_item_id", aweme2.getAid());
                GrouponTransStruct grouponTransStruct2 = aweme2.getGrouponTransStruct();
                if (grouponTransStruct2 != null && (strLIZJ2 = grouponTransStruct2.LIZJ()) != null) {
                    jSONObject2.put("initial_recommend_info", strLIZJ2);
                }
                if (z) {
                    if (awemeById != null && (grouponTransStruct = awemeById.getGrouponTransStruct()) != null && (strLIZJ = grouponTransStruct.LIZJ()) != null) {
                        jSONObject2.put("initial_recommend_info", strLIZJ);
                    }
                } else if (aweme != null && (roomLIZ = AwemeUtilsKt.LIZ(aweme)) != null) {
                    jSONObject2.put("room_id", String.valueOf(roomLIZ.getRoomId()));
                }
            }
            jSONObject2.put("live_entrance", "inner_feed");
            jSONObject2.put("groupon_session_id", NearbyInnerPageUtils.LIZIZ);
            jSONObject2.put("fresh_session_id", NearbyInnerPageUtils.LIZJ);
            jSONObject2.put("feed_list_id", NearbyInnerPageUtils.LIZLLL);
            if (z) {
                str = "fresh_inner_live";
            } else {
                str = "fresh_inner_feed";
            }
            jSONObject2.put("life_fresh_action_type", str);
            if (awemeById != null) {
                i = awemeById.feedPosition;
            } else {
                i = 0;
            }
            jSONObject2.put("inner_card_order", i + 1);
        }
        if (awemeById != null && awemeById.isNearbyFullFeed) {
            jSONObject2.put("groupon_session_id", awemeById.nearbySessionId);
            jSONObject2.put("fresh_session_id", awemeById.nearbyFreshSessionId);
            jSONObject2.put("outer_card_id", awemeById.getAid());
            jSONObject2.put("life_dual_order", String.valueOf(awemeById.feedPosition + 1));
        }
        C021S.LJFF(jSONObject2, mapJe);
        if (awemeById != null && (requestId3 = awemeById.getRequestId()) != null) {
            str3 = requestId3;
        }
        jSONObject2.put("initial_video_req_id", str3);
        jSONObject.put("life_extra_info", jSONObject2);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("log_info", jSONObject);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        ((Function2) aLambdaS13S1210000_23.l1).invoke("locallife_live_env_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        if (awemeById != null && (requestId2 = awemeById.getRequestId()) != null) {
            ((Function2) aLambdaS13S1210000_23.l1).invoke("initial_video_req_id", requestId2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S1210000_23(boolean z, GenericEffectChunkRequestHandler genericEffectChunkRequestHandler, Integer num, String str, int i) {
        super(1);
        this.$t = i;
        this.z3 = z;
        this.l2 = genericEffectChunkRequestHandler;
        this.l1 = num;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS13S1210000_23(Aweme aweme, Aweme aweme2, String str, Function2<? super String, ? super String, Unit> function2, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l2 = aweme;
        this.s0 = aweme2;
        this.l1 = str;
        this.z3 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S1210000_23(JSONObject jSONObject, JSONArray jSONArray, String str, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = jSONObject;
        this.l2 = jSONArray;
        this.s0 = str;
        this.z3 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S1210000_23(NearbyPageType nearbyPageType, NearbyC2DiamondPresenter nearbyC2DiamondPresenter, boolean z, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = nearbyPageType;
        this.l2 = nearbyC2DiamondPresenter;
        this.z3 = z;
        this.s0 = str;
    }
}
