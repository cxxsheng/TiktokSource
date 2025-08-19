package kotlin.jvm.internal;

import X.AbstractC19782212Lh;
import X.C01OV;
import X.C1487770oi4;
import X.C1753206n1;
import X.C19650511ng;
import X.C19698211vN;
import X.C19698411vP;
import X.C2440309aY;
import X.InterfaceC1162304Zu;
import android.content.DialogInterface;
import android.net.Uri;
import com.bytedance.android.gamecp.common.utils.GameMountMonitor;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.bytedance.android.gamecp.live_impl.RoomContext;
import com.bytedance.android.gamecp.live_impl.toolbar.AnchorToolbarView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.lynx.tasm.TemplateData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.following.ui.SelfFollowerRelationFragment;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.videoquality.meta.VideoQualityCodecParam;
import com.ss.android.ugc.aweme.videoquality.meta.VideoQualityCompileParam;
import com.ss.android.ugc.aweme.videoquality.meta.VideoQualityRemux;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.Charsets;

/* loaded from: classes35.dex */
public class ALambdaS63S0100100_39 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS63S0100100_39 aLambdaS63S0100100_39, Object obj) {
        TypedInput body;
        TypedByteArray typedByteArray;
        byte[] bytes;
        C01OV c01ov;
        boolean z;
        SsResponse resp = (SsResponse) obj;
        Intrinsics.checkNotNullParameter(resp, "resp");
        SelfFollowerRelationFragment selfFollowerRelationFragment = (SelfFollowerRelationFragment) aLambdaS63S0100100_39.l0;
        long j = aLambdaS63S0100100_39.j1;
        selfFollowerRelationFragment.getClass();
        Response responseRaw = resp.raw();
        if (responseRaw != null) {
            body = responseRaw.getBody();
        } else {
            body = null;
        }
        if (!(body instanceof TypedByteArray) || (typedByteArray = (TypedByteArray) body) == null || (bytes = typedByteArray.getBytes()) == null || (c01ov = (C01OV) resp.body()) == null) {
            return null;
        }
        Integer numLIZIZ = c01ov.LIZIZ();
        if (numLIZIZ != null && numLIZIZ.intValue() == 0 && c01ov.LIZ() != null) {
            z = true;
        } else {
            z = false;
        }
        selfFollowerRelationFragment.E = z;
        if (!z) {
            return null;
        }
        String str = new String(bytes, Charsets.UTF_8);
        TemplateData templateDataFromString = TemplateData.fromString(str);
        Intrinsics.checkNotNullExpressionValue(templateDataFromString, "fromString(...)");
        Map<Object, Object> map = templateDataFromString.toMap();
        if (map == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[prepareLynxInitData] server json: ");
        sb.append(str);
        sb.append(' ');
        sb.append(map);
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        map.put("request_duration", Long.valueOf(System.currentTimeMillis() - j));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("quick_area", map);
        linkedHashMap.put("__lynx_timing_flag", "__lynx_timing_actual_fmp");
        LynxInitDataWrapper.Companion.getClass();
        return LynxInitDataWrapper.Companion.LIZ(linkedHashMap);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS63S0100100_39 aLambdaS63S0100100_39, Object obj) {
        String hwbps;
        String softWareDecode;
        String hardWareEncode;
        String resolution;
        String bitrateLimit;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        VideoQualityCodecParam codec_param = ((VideoQualityCompileParam) aLambdaS63S0100100_39.l0).getCodec_param();
        String resolutionLimit = null;
        if (codec_param != null) {
            hwbps = codec_param.getHwbps();
        } else {
            hwbps = null;
        }
        creativeMobEvent.appendParam("hwbps", hwbps);
        VideoQualityCodecParam codec_param2 = ((VideoQualityCompileParam) aLambdaS63S0100100_39.l0).getCodec_param();
        if (codec_param2 != null) {
            softWareDecode = codec_param2.getSoftWareDecode();
        } else {
            softWareDecode = null;
        }
        creativeMobEvent.appendParam("softWareDecode", softWareDecode);
        VideoQualityCodecParam codec_param3 = ((VideoQualityCompileParam) aLambdaS63S0100100_39.l0).getCodec_param();
        if (codec_param3 != null) {
            hardWareEncode = codec_param3.getHardWareEncode();
        } else {
            hardWareEncode = null;
        }
        creativeMobEvent.appendParam("hardWareEncode", hardWareEncode);
        VideoQualityCodecParam codec_param4 = ((VideoQualityCompileParam) aLambdaS63S0100100_39.l0).getCodec_param();
        if (codec_param4 != null) {
            resolution = codec_param4.getResolution();
        } else {
            resolution = null;
        }
        creativeMobEvent.appendParam("resolution", resolution);
        VideoQualityRemux remux = ((VideoQualityCompileParam) aLambdaS63S0100100_39.l0).getRemux();
        if (remux != null) {
            bitrateLimit = remux.getBitrateLimit();
        } else {
            bitrateLimit = null;
        }
        creativeMobEvent.appendParam("bitrateLimit", bitrateLimit);
        VideoQualityRemux remux2 = ((VideoQualityCompileParam) aLambdaS63S0100100_39.l0).getRemux();
        if (remux2 != null) {
            resolutionLimit = remux2.getResolutionLimit();
        }
        creativeMobEvent.appendParam("resolutionLimit", resolutionLimit);
        creativeMobEvent.appendParam("status_code", "success");
        creativeMobEvent.appendParam("duration", aLambdaS63S0100100_39.j1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS63S0100100_39 aLambdaS63S0100100_39, Object obj) {
        String originUrl;
        InterfaceC1162304Zu interfaceC1162304Zu;
        String ownerUserId;
        Long lValueOf;
        String str;
        String string;
        Map<String, String> map;
        AbstractC19782212Lh abstractC19782212Lh = (AbstractC19782212Lh) obj;
        AnchorToolbarView anchorToolbarView = (AnchorToolbarView) aLambdaS63S0100100_39.l0;
        C2440309aY c2440309aY = (C2440309aY) abstractC19782212Lh.LIZ;
        anchorToolbarView.getClass();
        if (c2440309aY != null) {
            originUrl = c2440309aY.a;
        } else {
            originUrl = null;
        }
        if (originUrl != null && originUrl.length() != 0) {
            String liveTypeForH5 = HostProxy.getHostService().getLiveService().getLiveTypeForH5();
            String strLIZ = C1753206n1.LIZ(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("previous_page", "live_detail"), TuplesKt.to("previous_module", CollectionsKt__CollectionsJVMKt.listOf("promote_icon"))));
            String curUserId = HostProxy.getHostService().getUserService().getCurUserId();
            Room room = anchorToolbarView.d;
            if (room != null) {
                ownerUserId = room.getOwnerUserId();
            } else {
                ownerUserId = null;
            }
            String strValueOf = String.valueOf(ownerUserId);
            Room room2 = anchorToolbarView.d;
            if (room2 != null) {
                lValueOf = Long.valueOf(room2.getId());
            } else {
                lValueOf = null;
            }
            C19698211vN c19698211vN = new C19698211vN(liveTypeForH5, curUserId, strValueOf, String.valueOf(lValueOf), 0, strLIZ);
            String containerType = String.valueOf(c2440309aY.b);
            Intrinsics.checkNotNullParameter(originUrl, "originUrl");
            Intrinsics.checkNotNullParameter(containerType, "containerType");
            Uri.Builder builderBuildUpon = Uri.parse(originUrl).buildUpon();
            if (c19698211vN.LIZ) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("is_living", str).appendQueryParameter("live_type", c19698211vN.LIZIZ).appendQueryParameter("user_id", c19698211vN.LIZJ).appendQueryParameter("enter_from", c19698211vN.LIZLLL);
            String str2 = c19698211vN.LJ;
            if (str2 == null) {
                str2 = "";
            }
            Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("anchor_id", str2);
            String str3 = c19698211vN.LJFF;
            if (str3 == null) {
                str3 = "";
            }
            Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("room_id", str3).appendQueryParameter("category", "");
            Intrinsics.checkNotNullExpressionValue(builderAppendQueryParameter3, "appendQueryParameter(...)");
            Integer num = c19698211vN.LJIIIZ;
            if (num != null) {
                string = num.toString();
            } else {
                string = null;
            }
            C19698411vP.LIZ(builderAppendQueryParameter3, "promotion_scene", string);
            C19698411vP.LIZ(builderAppendQueryParameter3, "game_id", c19698211vN.LJI);
            C19698411vP.LIZ(builderAppendQueryParameter3, "game_name", c19698211vN.LJII);
            C19698411vP.LIZ(builderAppendQueryParameter3, "report_params", c19698211vN.LJIIL);
            C19698411vP.LIZ(builderAppendQueryParameter3, "open_params", c19698211vN.LJIILIIL);
            C19698411vP.LIZ(builderAppendQueryParameter3, "route", c19698211vN.LJIILJJIL);
            C19698411vP.LIZ(builderAppendQueryParameter3, "traffic_source", c19698211vN.LJIIJ);
            C19698411vP.LIZ(builderAppendQueryParameter3, "user_type", c19698211vN.LJIIJJI);
            String string2 = builderAppendQueryParameter3.build().toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            Uri.Builder builderAppendQueryParameter4 = Uri.parse("sslocal://webcast_webview").buildUpon().appendQueryParameter("url", string2);
            Map<String, Map<String, String>> mapLIZ = C1487770oi4.LIZ.getValue().LIZ();
            if (mapLIZ != null && (map = mapLIZ.get(containerType)) != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    builderAppendQueryParameter4.appendQueryParameter(entry.getKey(), entry.getValue());
                }
            }
            Uri uriBuild = builderAppendQueryParameter4.build();
            Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
            anchorToolbarView.r = uriBuild.getQueryParameter("url");
            anchorToolbarView.s = System.currentTimeMillis();
            if (!HostProxy.getHostService().getActionHandleService().handleWithCallback(anchorToolbarView.getContext(), uriBuild, new DialogInterface.OnDismissListener() { // from class: X.11ry
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    C1EWE.LIZIZ(4, "game-promote", "主播退出游戏推广页面，恢复直播");
                    HostProxy.getHostService().getLiveService().LJLJI(new InterfaceC19775612It() { // from class: X.11rz
                        @Override // X.InterfaceC19775612It
                        public final void onCancel() {
                        }

                        @Override // X.InterfaceC19775612It
                        public final void onGranted() {
                        }
                    });
                }
            })) {
                AnchorToolbarView.LJFF(GameMountMonitor.ErrorReason.HANDLE_SCHEMA_ERROR.getMsg(), null);
            }
        } else {
            ToastUtil.LIZ(R.string.__res_0x7f1135ac);
        }
        AnchorToolbarView anchorToolbarView2 = (AnchorToolbarView) aLambdaS63S0100100_39.l0;
        DATA data = abstractC19782212Lh.LIZ;
        anchorToolbarView2.getClass();
        RoomContext.g1.getClass();
        RoomContext roomContextLIZIZ = C19650511ng.LIZIZ("", "", "DEFAULT");
        if (roomContextLIZIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) roomContextLIZIZ.M.LIZ(roomContextLIZIZ, RoomContext.p1[9])) != null) {
            interfaceC1162304Zu.setValue(data);
        }
        AnchorToolbarView.LIZJ((AnchorToolbarView) aLambdaS63S0100100_39.l0, true, abstractC19782212Lh, Long.valueOf(aLambdaS63S0100100_39.j1), null, 24);
        ((AnchorToolbarView) aLambdaS63S0100100_39.l0).n = false;
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS63S0100100_39(SelfFollowerRelationFragment selfFollowerRelationFragment, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = selfFollowerRelationFragment;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS63S0100100_39(VideoQualityCompileParam videoQualityCompileParam, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = videoQualityCompileParam;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS63S0100100_39(AnchorToolbarView anchorToolbarView, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = anchorToolbarView;
        this.j1 = j;
    }
}
