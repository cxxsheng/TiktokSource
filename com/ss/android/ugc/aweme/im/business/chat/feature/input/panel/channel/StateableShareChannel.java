package com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.channel;

import X.AbstractC1718440ui7;
import X.C1745020vOz;
import X.C1838840xqJ;
import X.C1854550yFe;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.channel.StateableShareChannel;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.api.CouponFrequencyResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.api.FansGroupCouponApi;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.ALambdaS26S2200000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes29.dex */
public abstract class StateableShareChannel extends AbstractC1718440ui7 {
    public String LJIIJ;
    public boolean LJIIJJI;
    public RemoteImageView LJIIL;
    public DmtTextView LJIILIIL;

    public abstract int LJIILL();

    public abstract void LJIILLIIL(Context context, String str, String str2);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StateableShareChannel(InputPanelParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIIJ = "";
    }

    @Override // X.AbstractC1722200uoB
    public boolean LJII(Context context, Fragment fragment) throws Throwable {
        String groupType;
        Intrinsics.checkNotNullParameter(context, "context");
        String conversationId = this.LIZ.LIZ.getConversationId();
        SessionInfo sessionInfo = this.LIZ.LIZ;
        if (sessionInfo instanceof GroupSessionInfo) {
            groupType = ((GroupSessionInfo) sessionInfo).getGroupType();
        } else {
            groupType = LiveAudienceAvatarConfig.DEFAULT;
        }
        if (C1838840xqJ.LIZIZ.LIZJ().LJIIL(this.LIZ.LIZ.getConversationId())) {
            C1745020vOz.LJII(context, R.string.__res_0x7f1140b0, 0, 12);
            C1854550yFe.LJLL(0, this.LIZ.LIZ.getConversationId(), groupType);
            return false;
        }
        final ALambdaS26S2200000_34 aLambdaS26S2200000_34 = new ALambdaS26S2200000_34(context, this, conversationId, groupType, 0);
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(conversationId);
        if (longOrNull != null) {
            longOrNull.longValue();
            FansGroupCouponApi.LIZ.getClass();
            Single.fromObservable(FansGroupCouponApi.Companion.LIZ().getFrequency(Long.parseLong(conversationId), LJIILL())).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<CouponFrequencyResponse>() { // from class: X.0uoE
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    aLambdaS26S2200000_34.invoke(null);
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(CouponFrequencyResponse couponFrequencyResponse) {
                    String toast;
                    float f;
                    GroupSessionInfo groupSessionInfo;
                    CouponFrequencyResponse response = couponFrequencyResponse;
                    Intrinsics.checkNotNullParameter(response, "response");
                    this.a.LJIIJJI = true;
                    if (response.status_code == 0) {
                        boolean zLJJLIIIJLJLI = response.LJJLIIIJLJLI();
                        SessionInfo sessionInfo2 = this.a.LIZ.LIZ;
                        if ((sessionInfo2 instanceof GroupSessionInfo) && (groupSessionInfo = (GroupSessionInfo) sessionInfo2) != null) {
                            groupSessionInfo.setReachCommodityShareFreq(!zLJJLIIIJLJLI);
                        }
                        RemoteImageView remoteImageView = this.a.LJIIL;
                        float f2 = 1.0f;
                        if (remoteImageView != null) {
                            if (zLJJLIIIJLJLI) {
                                f = 1.0f;
                            } else {
                                f = 0.5f;
                            }
                            remoteImageView.setAlpha(f);
                        }
                        DmtTextView dmtTextView = this.a.LJIILIIL;
                        if (dmtTextView != null) {
                            if (!zLJJLIIIJLJLI) {
                                f2 = 0.5f;
                            }
                            dmtTextView.setAlpha(f2);
                        }
                        StateableShareChannel stateableShareChannel = this.a;
                        if (zLJJLIIIJLJLI || (toast = response.getToast()) == null) {
                            toast = "";
                        }
                        stateableShareChannel.LJIIJ = toast;
                        aLambdaS26S2200000_34.invoke(Boolean.valueOf(zLJJLIIIJLJLI));
                    }
                }
            });
            return true;
        }
        aLambdaS26S2200000_34.invoke(null);
        return true;
    }

    public void LJIIZILJ(Context context, int i, String groupId, String groupType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(groupType, "groupType");
        C1745020vOz.LJIIIIZZ(context, this.LJIIJ, 0, 12);
    }
}
