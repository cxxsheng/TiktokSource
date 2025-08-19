package kotlin.jvm.internal;

import X.C0C1K;
import X.C0C2M;
import X.C274780Aj3;
import X.C309360Bxj;
import X.InterfaceC1162204Zt;
import X.InterfaceC296260Bcb;
import android.app.Activity;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.voicechat.emoji.VoiceChatInteractEmojiPanel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.emoji.KtvRoomInteractEmojiPanel;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.KtvHostConfig;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes52.dex */
public class ALambdaS88S1200000_6 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS88S1200000_6 aLambdaS88S1200000_6, Object obj) {
        Throwable th = (Throwable) obj;
        if (Intrinsics.areEqual(aLambdaS88S1200000_6.s0, "message")) {
            if (th instanceof ApiServerException) {
                DmtToast.makeNeutralToast((Activity) aLambdaS88S1200000_6.l1, ((ApiServerException) th).getErrorMsg()).show();
            }
            InterfaceC296260Bcb interfaceC296260Bcb = (InterfaceC296260Bcb) aLambdaS88S1200000_6.l2;
            if (interfaceC296260Bcb != null) {
                interfaceC296260Bcb.LIZIZ();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS88S1200000_6 aLambdaS88S1200000_6, Object obj) {
        KtvHostConfig value;
        int i;
        InterfaceC1162204Zt<KtvHostConfig> interfaceC1162204ZtLJFF = C309360Bxj.LJFF().LJFF();
        if (interfaceC1162204ZtLJFF != null) {
            value = interfaceC1162204ZtLJFF.getValue();
        } else {
            value = null;
        }
        int i2 = C0C2M.LIZ[((LinkApi.UpdateMcAction) aLambdaS88S1200000_6.l1).ordinal()];
        int i3 = 1;
        if (i2 != 1) {
            if (i2 == 2) {
                if (value != null) {
                    i3 = value.LIZ;
                } else {
                    i3 = -1;
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("passed an error argument on action: ");
                sb.append(((LinkApi.UpdateMcAction) aLambdaS88S1200000_6.l1).ordinal());
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
        } else if (value != null) {
            i3 = value.LIZ;
        }
        if (value != null) {
            i = value.LIZIZ;
        } else {
            i = 0;
        }
        KtvHostConfig.UpdateMcStatus updateMcStatus = new KtvHostConfig.UpdateMcStatus(i3, i, aLambdaS88S1200000_6.s0, ((LinkApi.UpdateMcAction) aLambdaS88S1200000_6.l1).ordinal());
        InterfaceC1162204Zt<KtvHostConfig> interfaceC1162204ZtLJFF2 = C309360Bxj.LJFF().LJFF();
        if (interfaceC1162204ZtLJFF2 != null) {
            interfaceC1162204ZtLJFF2.setValue(updateMcStatus);
        }
        ((Function1) aLambdaS88S1200000_6.l2).invoke(updateMcStatus);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS88S1200000_6 aLambdaS88S1200000_6, Object obj) {
        String str;
        KtvHostConfig.UpdateMcStatus it = (KtvHostConfig.UpdateMcStatus) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String anchorId = ((VoiceChatInteractEmojiPanel) aLambdaS88S1200000_6.l2).getRoom().getAnchorId();
        anchorId.toString();
        String str2 = aLambdaS88S1200000_6.s0;
        str2.toString();
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("live_type", "voice_live"), TuplesKt.to("anchor_id", anchorId), TuplesKt.to("room_id", String.valueOf(((VoiceChatInteractEmojiPanel) aLambdaS88S1200000_6.l2).getRoom().getId())), TuplesKt.to("function_type", "ktv"), TuplesKt.to("to_user_id", str2));
        if (((LinkApi.UpdateMcAction) aLambdaS88S1200000_6.l1) == LinkApi.UpdateMcAction.SET_KTV_HOST) {
            ((VoiceChatInteractEmojiPanel) aLambdaS88S1200000_6.l2).getUserInfo().setMcStatus(1L);
            ToastUtil.centerToast(R.string.__res_0x7f11a20b);
            str = "livesdk_audience_host_set_up";
        } else {
            ((VoiceChatInteractEmojiPanel) aLambdaS88S1200000_6.l2).getUserInfo().setMcStatus(0L);
            ToastUtil.centerToast(R.string.__res_0x7f11a216);
            mapHashMapOf.put("user_type", "anchor");
            str = "livesdk_audience_host_cancel";
        }
        MiddlewareLiveLogger.inst().sendLog(str, mapHashMapOf, IRoom.class, C274780Aj3.class);
        C0C1K panelItemAdapter = ((VoiceChatInteractEmojiPanel) aLambdaS88S1200000_6.l2).getPanelItemAdapter();
        if (panelItemAdapter != null) {
            panelItemAdapter.LLLLIL(((VoiceChatInteractEmojiPanel) aLambdaS88S1200000_6.l2).getPanelItems());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS88S1200000_6 aLambdaS88S1200000_6, Object obj) {
        String str;
        KtvHostConfig.UpdateMcStatus it = (KtvHostConfig.UpdateMcStatus) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str2 = aLambdaS88S1200000_6.s0;
        str2.toString();
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("live_type", "voice_live"), TuplesKt.to("anchor_id", ((KtvRoomInteractEmojiPanel) aLambdaS88S1200000_6.l2).getRoom().getAnchorId()), TuplesKt.to("room_id", String.valueOf(((KtvRoomInteractEmojiPanel) aLambdaS88S1200000_6.l2).getRoom().getId())), TuplesKt.to("function_type", "ktv"), TuplesKt.to("to_user_id", str2));
        if (((LinkApi.UpdateMcAction) aLambdaS88S1200000_6.l1) == LinkApi.UpdateMcAction.SET_KTV_HOST) {
            ((KtvRoomInteractEmojiPanel) aLambdaS88S1200000_6.l2).getUserInfo().setMcStatus(1L);
            ToastUtil.centerToast(R.string.__res_0x7f11a20b);
            str = "livesdk_audience_host_set_up";
        } else {
            ((KtvRoomInteractEmojiPanel) aLambdaS88S1200000_6.l2).getUserInfo().setMcStatus(0L);
            ToastUtil.centerToast(R.string.__res_0x7f11a216);
            mapHashMapOf.put("user_type", "anchor");
            str = "livesdk_audience_host_cancel";
        }
        MiddlewareLiveLogger.inst().sendLog(str, mapHashMapOf, IRoom.class, C274780Aj3.class);
        C0C1K panelItemAdapter = ((KtvRoomInteractEmojiPanel) aLambdaS88S1200000_6.l2).getPanelItemAdapter();
        if (panelItemAdapter != null) {
            panelItemAdapter.LLLLIL(((KtvRoomInteractEmojiPanel) aLambdaS88S1200000_6.l2).getPanelItems());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS88S1200000_6(KtvRoomInteractEmojiPanel ktvRoomInteractEmojiPanel, String str, LinkApi.UpdateMcAction updateMcAction, int i) {
        super(1);
        this.$t = i;
        this.l2 = ktvRoomInteractEmojiPanel;
        this.s0 = str;
        this.l1 = updateMcAction;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS88S1200000_6(VoiceChatInteractEmojiPanel voiceChatInteractEmojiPanel, String str, LinkApi.UpdateMcAction updateMcAction, int i) {
        super(1);
        this.$t = i;
        this.l2 = voiceChatInteractEmojiPanel;
        this.s0 = str;
        this.l1 = updateMcAction;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS88S1200000_6(String str, Activity activity, InterfaceC296260Bcb interfaceC296260Bcb, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = activity;
        this.l2 = interfaceC296260Bcb;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS88S1200000_6(LinkApi.UpdateMcAction updateMcAction, LinkApi.UpdateMcAction updateMcAction2, String str, Function1<? super KtvHostConfig.UpdateMcStatus, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = updateMcAction;
        this.s0 = updateMcAction2;
        this.l2 = str;
    }
}
