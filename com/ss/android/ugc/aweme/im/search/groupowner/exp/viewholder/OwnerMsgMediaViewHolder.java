package com.ss.android.ugc.aweme.im.search.groupowner.exp.viewholder;

import X.C1745320vPT;
import X.C1754270vdu;
import X.C555440Ljf;
import X.InterfaceC558320LoJ;
import Y.AConsumerS100S0100000_13;
import Y.AUListenerS0S0112000_4;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.im.core.client.MessageOperatorImpl;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.RoundingParams;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.search.groupowner.exp.viewholder.OwnerMsgMediaViewHolder;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public final class OwnerMsgMediaViewHolder extends OwnerMsgBaseViewHolder {
    public static final List<Long> k = new ArrayList();
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public long j;

    public final RemoteImageView l2() {
        return (RemoteImageView) this.f.getValue();
    }

    public final TextView m2() {
        return (TextView) this.i.getValue();
    }

    public static boolean k2(Message message) {
        if (message.getMsgType() != 8 && message.getMsgType() != 30 && message.getMsgType() != 117 && message.getMsgType() != 86) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OwnerMsgMediaViewHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 585));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 588));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 587));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 586));
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        l2().getHierarchy().setRoundingParams(RoundingParams.fromCornersRadius(DuxUnitExtensionKt.LIZIZ(context, 6.0f)));
    }

    public final void i2(final Message message) {
        EncryptUrlModel poster;
        Object contentObj = message.getContentObj();
        if (contentObj == null) {
            contentObj = C1754270vdu.LIZIZ().LJLIL(message, true);
        }
        UrlModel displayPoster = null;
        if (!(contentObj instanceof BaseContent)) {
            contentObj = null;
        }
        final BaseContent baseContent = (BaseContent) contentObj;
        boolean z = baseContent instanceof StoryPictureContent;
        if (z) {
            poster = ((StoryPictureContent) baseContent).getOriginUrl();
        } else {
            if (baseContent instanceof StoryVideoContent) {
                poster = ((StoryVideoContent) baseContent).getPoster();
            }
            j2(null);
        }
        if (poster != null) {
            if (poster.hasUrlList("medium")) {
                if (z) {
                    displayPoster = ((StoryPictureContent) baseContent).getUrl("medium");
                } else if (baseContent instanceof StoryVideoContent) {
                    displayPoster = ((StoryVideoContent) baseContent).getDisplayPoster("medium");
                }
                j2(displayPoster);
                return;
            }
            poster.fetchUrlList("medium", new InterfaceC558320LoJ() { // from class: X.0MFl
                @Override // X.InterfaceC558320LoJ
                public final void onFailure(Throwable t2) {
                    Intrinsics.checkNotNullParameter(t2, "t");
                    IMLog.e(t2);
                }

                @Override // X.InterfaceC558320LoJ
                public final void LIZ(C408980Fu1 result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    this.LIZ.i2(message);
                    Message message2 = message;
                    BaseContent baseContent2 = baseContent;
                    Intrinsics.checkNotNull(baseContent2, "null cannot be cast to non-null type kotlin.Any");
                    message2.updateContent(baseContent2);
                    Message message3 = message;
                    UpdateMessageParam.LJIIIIZZ.getClass();
                    CommonExtKt.LJJLIIIJ(message3, UpdateMessageParam.LJIIJ);
                }
            });
            return;
        }
        j2(null);
    }

    public final void j2(UrlModel urlModel) {
        if (urlModel == null) {
            l2().setActualImageResource(R.drawable.im_emoji_loading);
            return;
        }
        ColorDrawable colorDrawable = new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060040));
        C555440Ljf c555440Ljf = new C555440Ljf(l2());
        c555440Ljf.LIZ.LJFF = l2().getLayoutParams().width;
        int i = l2().getLayoutParams().height;
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LJI = i;
        frescoLoadParams.setUrlModel(urlModel);
        c555440Ljf.LIZ("cause_OwnerMsgMediaViewHolder");
        c555440Ljf.LIZ.setConfig(Bitmap.Config.RGB_565);
        c555440Ljf.LIZ.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
        c555440Ljf.LIZ.setUseEncrypt(C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache());
        ScalingUtils.ScaleType scaleType = ScalingUtils.ScaleType.CENTER_CROP;
        FrescoLoadParams frescoLoadParams2 = c555440Ljf.LIZ;
        frescoLoadParams2.LJJIJIIJIL = scaleType;
        frescoLoadParams2.LJJIIZ = colorDrawable;
        frescoLoadParams2.LJJIIZI = scaleType;
        frescoLoadParams2.LJJIIJ = colorDrawable;
        frescoLoadParams2.LJJIIJZLJL = scaleType;
        ImFrescoHelper.loadFresco(frescoLoadParams2);
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0155  */
    @Override // com.ss.android.ugc.aweme.im.search.groupowner.exp.viewholder.OwnerMsgBaseViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(com.bytedance.im.core.model.Message r10) {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.search.groupowner.exp.viewholder.OwnerMsgMediaViewHolder.h2(com.bytedance.im.core.model.Message):void");
    }

    public final void p2(int i, final Message message) {
        Map<String, String> localExt = message.getLocalExt();
        Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
        localExt.put("owner_msg_update_aweme_validity_tms", String.valueOf(System.currentTimeMillis()));
        Map<String, String> localExt2 = message.getLocalExt();
        Intrinsics.checkNotNullExpressionValue(localExt2, "getLocalExt(...)");
        localExt2.put("l:aweme_state", String.valueOf(i));
        MessageOperatorImpl messageOperatorImplLIZ = C1745320vPT.LIZ();
        IRequestListener<Message> iRequestListener = new IRequestListener<Message>() { // from class: X.0Lt9
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                String string;
                if (iMError == null || (string = iMError.toString()) == null) {
                    string = "";
                }
                IMLog.LIZJ(string);
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Message message2) {
                Long lValueOf;
                int i2;
                int i3;
                Message message3 = message2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("update success: ");
                if (message3 != null) {
                    lValueOf = Long.valueOf(message3.getMsgId());
                } else {
                    lValueOf = null;
                }
                sb.append(lValueOf);
                IMLog.i(StringBuilderCache.release(sb));
                if (message3 != null) {
                    long msgId = message3.getMsgId();
                    final OwnerMsgMediaViewHolder ownerMsgMediaViewHolder = this.a;
                    if (msgId == ownerMsgMediaViewHolder.j) {
                        final Message message4 = message;
                        final boolean zLJJJJI = C1754270vdu.LIZIZ().LJJJJI(message);
                        if (ownerMsgMediaViewHolder.l2().getVisibility() == 0 && zLJJJJI) {
                            return;
                        }
                        if (ownerMsgMediaViewHolder.l2().getVisibility() != 0 && !zLJJJJI) {
                            return;
                        }
                        Context context = ownerMsgMediaViewHolder.itemView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        int iLIZJ = DuxUnitExtensionKt.LIZJ(context, 112);
                        Context context2 = ownerMsgMediaViewHolder.itemView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        final int iLIZJ2 = DuxUnitExtensionKt.LIZJ(context2, 20);
                        if (zLJJJJI) {
                            i2 = iLIZJ2;
                            i3 = iLIZJ;
                        } else {
                            i2 = iLIZJ;
                            i3 = iLIZJ2;
                        }
                        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i2, i3);
                        valueAnimatorOfInt.setDuration(200L);
                        valueAnimatorOfInt.addUpdateListener(new AUListenerS0S0112000_4(iLIZJ, iLIZJ2, ownerMsgMediaViewHolder, zLJJJJI, 0));
                        Intrinsics.checkNotNull(valueAnimatorOfInt);
                        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.08GD
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animator) {
                                Intrinsics.checkNotNullParameter(animator, "animator");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationRepeat(Animator animator) {
                                Intrinsics.checkNotNullParameter(animator, "animator");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animator) {
                                int i4;
                                Intrinsics.checkNotNullParameter(animator, "animator");
                                int i5 = 8;
                                if (zLJJJJI) {
                                    ownerMsgMediaViewHolder.m2().setVisibility(8);
                                    ImageView imageView = (ImageView) ownerMsgMediaViewHolder.g.getValue();
                                    OwnerMsgMediaViewHolder ownerMsgMediaViewHolder2 = ownerMsgMediaViewHolder;
                                    Message message5 = message4;
                                    ownerMsgMediaViewHolder2.getClass();
                                    if (OwnerMsgMediaViewHolder.k2(message5)) {
                                        i4 = 0;
                                    } else {
                                        i4 = 8;
                                    }
                                    imageView.setVisibility(i4);
                                    ImageView imageView2 = (ImageView) ownerMsgMediaViewHolder.h.getValue();
                                    OwnerMsgMediaViewHolder ownerMsgMediaViewHolder3 = ownerMsgMediaViewHolder;
                                    Message message6 = message4;
                                    ownerMsgMediaViewHolder3.getClass();
                                    if (message6.getMsgType() == 12 || message6.getMsgType() == 77) {
                                        i5 = 0;
                                    }
                                    imageView2.setVisibility(i5);
                                    return;
                                }
                                ownerMsgMediaViewHolder.l2().setVisibility(8);
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animator) {
                                Intrinsics.checkNotNullParameter(animator, "animator");
                                if (zLJJJJI) {
                                    ownerMsgMediaViewHolder.l2().setVisibility(0);
                                    ownerMsgMediaViewHolder.l2().setAlpha(0.0f);
                                    ViewGroup.LayoutParams layoutParams = ownerMsgMediaViewHolder.l2().getLayoutParams();
                                    layoutParams.height = iLIZJ2;
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(ownerMsgMediaViewHolder.l2(), layoutParams);
                                    return;
                                }
                                ((ImageView) ownerMsgMediaViewHolder.g.getValue()).setVisibility(8);
                                ((ImageView) ownerMsgMediaViewHolder.h.getValue()).setVisibility(8);
                                ownerMsgMediaViewHolder.m2().setVisibility(0);
                                ownerMsgMediaViewHolder.m2().setAlpha(0.0f);
                            }
                        });
                        valueAnimatorOfInt.start();
                    }
                }
            }
        };
        UpdateMessageParam.LJIIIIZZ.getClass();
        messageOperatorImplLIZ.LJIILJJIL(message, iRequestListener, UpdateMessageParam.LJIIJJI);
    }

    public final void o2(Message message, BaseContent baseContent) {
        String str;
        Long longOrNull;
        if ((message.getMsgType() == 8 || message.getMsgType() == 168 || message.getMsgType() == 77 || message.getMsgType() == 12) && (baseContent instanceof ShareAwemeContent)) {
            ArrayList arrayList = (ArrayList) k;
            if (arrayList.contains(Long.valueOf(message.getMsgId())) && message.getLocalExt().containsKey("owner_msg_update_aweme_validity_tms") && (str = message.getLocalExt().get("owner_msg_update_aweme_validity_tms")) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null && System.currentTimeMillis() - longOrNull.longValue() < Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
                return;
            }
            arrayList.add(Long.valueOf(message.getMsgId()));
            CommonNetApiUtil.LJFF("", String.valueOf(message.getConversationShortId()), SetsKt__SetsKt.mutableSetOf(((ShareAwemeContent) baseContent).getItemId())).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS486S0200000_13(this, message, 110), 81), new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(message, 533), 81));
        }
    }
}
