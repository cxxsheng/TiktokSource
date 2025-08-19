package com.ss.android.ugc.aweme.im.group.impl.business.setting.item;

import X.C0FQ7;
import X.C0K1W;
import X.C1723450uqC;
import X.C1839270xr0;
import X.C20432514qW;
import X.C20433114qc;
import X.C20433614qh;
import X.C398730FdU;
import X.C531960Kmt;
import X.C561220Lsz;
import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.core.client.callback.IRequestListener2;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationAuditListResult;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.proto.ConversationApplyInfo;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ImEnterGroupApplySetting;
import com.ss.android.ugc.aweme.im.extension.ThreadExtensionKt;
import com.ss.android.ugc.aweme.im.group.api.model.common.GroupOwnerABConstantsKt;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupApplyEnterBlock;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.exview.ImImageView;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS32S0300100_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class GroupApplyEnterBlock extends CommonSettingTextBlock<GroupApplyEnterBlock> {
    public final Lazy z;

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock
    public final void LJJIZ() {
        String conversationId;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f3733t);
        long jLJLJI = ConversationExtKt.LJLJI(conversationLJII);
        C1839270xr0 c1839270xr0 = C1839270xr0.LIZIZ;
        Context context = LJIILJJIL().getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        Activity activity = (Activity) context;
        int i = (int) jLJLJI;
        if (conversationLJII != null) {
            conversationId = conversationLJII.getConversationId();
        } else {
            conversationId = null;
        }
        c1839270xr0.LJJIFFI(activity, i, conversationId);
    }

    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final void onResume() {
        long conversationShortId;
        super.onResume();
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f3733t);
        if (this.g != 8 && GroupOwnerABConstantsKt.LIZIZ(conversationLJII)) {
            if (ConversationExtKt.LLJJ(conversationLJII)) {
                if (!((Boolean) C531960Kmt.LIZ.LIZIZ(this.f3733t, GroupOwnerABConstantsKt.LJIIJJI)).booleanValue()) {
                    return;
                }
            } else if (!ConversationExtKt.LLILZ(conversationLJII)) {
                return;
            }
            Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(this.f3733t);
            if (conversationLJII2 != null) {
                conversationShortId = conversationLJII2.getConversationShortId();
            } else {
                conversationShortId = 0;
            }
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            C20432514qW c20432514qWLIZ = C20433114qc.LIZ();
            int fetchApplyPageCount = ((ImEnterGroupApplySetting.Config) ImEnterGroupApplySetting.LIZIZ.getValue()).getFetchApplyPageCount() + 1;
            IRequestListener2<ConversationAuditListResult> iRequestListener2 = new IRequestListener2<ConversationAuditListResult>() { // from class: X.0Lu4
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) throws JSONException {
                    String string;
                    IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("enter review block get audit fail: ");
                    if (iMError != null) {
                        string = iMError.toString();
                    } else {
                        string = null;
                    }
                    sb.append(string);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                    GroupApplyEnterBlock.LJJJ(this, false, iMError, jElapsedRealtime2, jElapsedRealtime2, null, 48);
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener2
                public final void onSuccessWithInfo(ConversationAuditListResult conversationAuditListResult, IMError iMError) {
                    ThreadExtensionKt.LIZ(new ALambdaS32S0300100_13(conversationAuditListResult, this, jElapsedRealtime, iMError, 0));
                }
            };
            c20432514qWLIZ.getClass();
            C20432514qW.LIZJ("getNewestAuditList");
            C20433614qh.LIZLLL().LLLLLZL(0L, fetchApplyPageCount, conversationShortId, iRequestListener2);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI
    public final void LJJIIZI() {
        super.LJJIIZI();
        if (((Boolean) C531960Kmt.LIZ.LIZIZ(this.f3733t, GroupOwnerABConstantsKt.LJIIJJI)).booleanValue()) {
            return;
        }
        if (ConversationExtKt.LJIIZILJ(C1723450uqC.LIZ().LJII(this.f3733t))) {
            LJJIIJ(0);
        } else {
            LJJIIJ(8);
        }
        if (this.s.LJ > 0) {
            ImImageView imImageView = new ImImageView(LJJI());
            imImageView.setImageResource(R.drawable.im_icon_line_12);
            ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(UExKt.LIZIZ(12), UExKt.LIZIZ(12));
            layoutParams.leftToLeft = 0;
            layoutParams.topToTop = R.id._0o__res_0x7f0aadcd;
            layoutParams.bottomToBottom = R.id._0o__res_0x7f0aadcd;
            View viewLJIILJJIL = LJIILJJIL();
            Intrinsics.checkNotNull(viewLJIILJJIL, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
            ((ViewGroup) viewLJIILJJIL).addView(imImageView, layoutParams);
            DuxTextView duxTextViewLJJIJLIJ = LJJIJLIJ();
            if (duxTextViewLJJIJLIJ != null) {
                IMViewExtKt.LIZJ(duxTextViewLJJIJLIJ, UExKt.LIZIZ(16));
            }
        }
        ((C398730FdU) this.z.getValue()).d.observe(this, new C0K1W(new ALambdaS897S0100000_13(this, 465)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupApplyEnterBlock(C0FQ7 data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 501));
    }

    public static void LJJJ(GroupApplyEnterBlock groupApplyEnterBlock, boolean z, IMError iMError, long j, long j2, ConversationAuditListResult conversationAuditListResult, int i) throws JSONException {
        Integer numValueOf;
        Integer numValueOf2;
        List<ConversationApplyInfo> list;
        ConversationAuditListResult conversationAuditListResult2 = conversationAuditListResult;
        String strJoinToString$default = null;
        if ((i & 32) != 0) {
            conversationAuditListResult2 = null;
        }
        groupApplyEnterBlock.getClass();
        C561220Lsz c561220Lsz = C561220Lsz.LIZIZ;
        String str = groupApplyEnterBlock.f3733t;
        if (iMError != null) {
            numValueOf = Integer.valueOf(iMError.getStatus());
            numValueOf2 = Integer.valueOf(iMError.getCode());
        } else {
            numValueOf = null;
            numValueOf2 = null;
        }
        JSONObject jSONObject = new JSONObject();
        if (conversationAuditListResult2 != null && (list = conversationAuditListResult2.LIZIZ) != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS367S0000000_13.get$arr$(146), 30, null);
        }
        jSONObject.put("apply_ids", strJoinToString$default);
        C561220Lsz.LIZIZ(c561220Lsz, "scene_group_manager", str, true, z, numValueOf, numValueOf2, j, j2, 0L, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
    }
}
