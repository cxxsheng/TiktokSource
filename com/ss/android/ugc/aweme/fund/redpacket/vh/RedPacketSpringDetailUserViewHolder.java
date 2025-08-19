package com.ss.android.ugc.aweme.fund.redpacket.vh;

import X.AbstractC1829010xaS;
import X.C0FF8;
import X.C1474805jD;
import X.C1734090v7M;
import X.C2185261AXp;
import X.C23435090c;
import X.InterfaceC1032500crl;
import X.InterfaceC1829040xaV;
import X.RunnableC2185281AXr;
import Y.ACListenerS21S0400000_34;
import Y.ACListenerS40S0100000_2;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.fund.redpacket.RedPacketReceiveActivity;
import com.ss.android.ugc.aweme.fund.redpacket.experiment.IMRedPacketDetailRewardConfig;
import com.ss.android.ugc.aweme.fund.redpacket.experiment.IMRedPacketDetailRewardSettings;
import com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketUtils;
import com.ss.android.ugc.aweme.fund.redpacket.vh.RedPacketSpringDetailUserViewHolder;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketViewModel;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS170S1100000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class RedPacketSpringDetailUserViewHolder extends AbstractC1829010xaS {
    public static final /* synthetic */ int p = 0;
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public EntryLightInteractionConf k;
    public C2185261AXp l;

    /* renamed from: m, reason: collision with root package name */
    public String f10303m;
    public final Lazy n;
    public final Function1<View, Unit> o;

    public final RedPacketReceiveActivity o2() {
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.ss.android.ugc.aweme.fund.redpacket.RedPacketReceiveActivity");
        return (RedPacketReceiveActivity) context;
    }

    public final DuxTextView p2() {
        return (DuxTextView) this.b.getValue();
    }

    public final <T extends View> T m2(int i) {
        T t2 = (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, i);
        Intrinsics.checkNotNullExpressionValue(t2, "findViewById(...)");
        return t2;
    }

    public final void l2(String str) {
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZIZ = str;
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "RedPacketSpringDetailUserViewHolder-enterPersonDetail";
        IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS170S1100000_46(this, str, 17));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RedPacketSpringDetailUserViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 656));
        this.a = lazy;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 663));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 662));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 654));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 655));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 660));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 659));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 657));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 658));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 661));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 664));
        ALambdaS930S0100000_46 aLambdaS930S0100000_46 = new ALambdaS930S0100000_46(this, 445);
        this.o = aLambdaS930S0100000_46;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) lazy.getValue(), new ACListenerS40S0100000_2(aLambdaS930S0100000_46, (Function1<? super View, Unit>) 2276));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(p2(), new ACListenerS40S0100000_2(aLambdaS930S0100000_46, (Function1<? super View, Unit>) 2276));
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [T, com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember] */
    public final void k2(C2185261AXp receivedUser) throws Resources.NotFoundException {
        int i;
        int i2;
        String strLJ;
        boolean z;
        String strRelease;
        Intrinsics.checkNotNullParameter(receivedUser, "receivedUser");
        if (Intrinsics.areEqual(this.l, receivedUser)) {
            return;
        }
        this.l = receivedUser;
        ImFrescoHelper.LIZIZ((SimpleDraweeView) this.a.getValue(), receivedUser.LIZIZ(), "ImFrescoHelper.bindAvatar0");
        String strLIZIZ = C1734090v7M.LIZIZ(receivedUser.LJFF(), receivedUser.LIZJ(), this.f10303m);
        p2().setText(strLIZIZ);
        TextView textView = (TextView) this.c.getValue();
        RedPacketUtils redPacketUtils = RedPacketUtils.LIZ;
        Long lValueOf = Long.valueOf(receivedUser.LIZLLL());
        redPacketUtils.getClass();
        textView.setText(RedPacketUtils.LJI(lValueOf));
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        RedPacketUtils.LJIIIZ(receivedUser.LJFF(), new Function1<IMUser, Unit>() { // from class: com.ss.android.ugc.aweme.fund.redpacket.vh.RedPacketSpringDetailUserViewHolder$bind$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:6:0x000c  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.ss.android.ugc.aweme.im.service.model.IMUser r3) {
                /*
                    r2 = this;
                    com.ss.android.ugc.aweme.im.service.model.IMUser r3 = (com.ss.android.ugc.aweme.im.service.model.IMUser) r3
                    kotlin.jvm.internal.Ref$ObjectRef<java.lang.String> r1 = r2
                    if (r3 == 0) goto Lc
                    java.lang.String r0 = r3.getUid()
                    if (r0 != 0) goto Le
                Lc:
                    java.lang.String r0 = ""
                Le:
                    r1.element = r0
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.fund.redpacket.vh.RedPacketSpringDetailUserViewHolder$bind$1.invoke(java.lang.Object):java.lang.Object");
            }
        });
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = RedPacketUtils.LJIIIIZZ(this.f10303m, receivedUser.LJFF(), new ALambdaS888S0100000_4(objectRef2, (Ref.ObjectRef<CharSequence>) 246));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.i.getValue(), new ACListenerS21S0400000_34(this, objectRef, objectRef2, receivedUser, 2));
        View view = (View) this.f.getValue();
        if (receivedUser.LJI()) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
        ImageView imageView = (ImageView) this.g.getValue();
        if (receivedUser.LJI()) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        imageView.setVisibility(i2);
        ((TextView) this.f.getValue()).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(o2(), R.color.__res_0x7f060f6c));
        ((ImageView) this.g.getValue()).setImageResource(R.drawable.__res_0x7f082873);
        C1474805jD.LIZ((View) this.a.getValue(), strLIZIZ);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(p2().getText());
        spannableStringBuilder.append(((AppCompatTextView) this.e.getValue()).getText());
        spannableStringBuilder.append(((AppCompatTextView) this.c.getValue()).getText());
        spannableStringBuilder.append(((AppCompatTextView) this.f.getValue()).getText());
        C1474805jD.LIZ(this.itemView, spannableStringBuilder.toString());
        long jLIZ = receivedUser.LIZ() + receivedUser.LJ();
        TextView textView2 = (TextView) this.e.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(RedPacketUtils.LIZJ(Long.valueOf(jLIZ)));
        sb.append(' ');
        sb.append(C23435090c.LIZ(R.string.__res_0x7f114761));
        textView2.setText(StringBuilderCache.release(sb));
        RedPacketUtils.LJFF((DuxTextView) this.e.getValue());
        if (receivedUser.LJ() > 0) {
            String receiveUserRewardDesc = ((IMRedPacketDetailRewardConfig) IMRedPacketDetailRewardSettings.LIZIZ.getValue()).getReceiveUserRewardDesc();
            String strLIZJ = RedPacketUtils.LIZJ(Long.valueOf(receivedUser.LJ()));
            if (receiveUserRewardDesc != null && receiveUserRewardDesc.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(receiveUserRewardDesc);
                sb2.append(' ');
                String str = String.format(C23435090c.LIZ(R.string.__res_0x7f1147aa), Arrays.copyOf(new Object[]{strLIZJ}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                sb2.append(str);
                strRelease = StringBuilderCache.release(sb2);
            } else {
                strRelease = String.format(C23435090c.LIZ(R.string.__res_0x7f1147a9), Arrays.copyOf(new Object[]{strLIZJ}, 1));
                Intrinsics.checkNotNullExpressionValue(strRelease, "format(...)");
            }
            ((TextView) this.j.getValue()).setText(strRelease);
            ((View) this.j.getValue()).setVisibility(0);
        } else {
            ((View) this.j.getValue()).setVisibility(8);
        }
        EntryLightInteractionConf entryLightInteractionConfLJIIIIZZ = LightInteractionService.LIZIZ.LJIIIIZZ("redpacket_detail", receivedUser.LJFF());
        this.k = entryLightInteractionConfLJIIIIZZ;
        if (entryLightInteractionConfLJIIIIZZ != null && (strLJ = entryLightInteractionConfLJIIIIZZ.LJ()) != null && strLJ.length() != 0 && ((RedPacketViewModel) this.n.getValue()).e.LIZ.length() != 0) {
            UrlModel urlModel = new UrlModel();
            urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(strLJ));
            ImFrescoHelper.LJJIIZI(o2(), urlModel, new DummyImageLoadListener() { // from class: X.1AXs
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                    ((View) this.a.i.getValue()).setVisibility(8);
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    if (bitmap != null) {
                        ((View) this.a.i.getValue()).setVisibility(0);
                        ((ImageView) this.a.h.getValue()).setImageBitmap(bitmap);
                        RedPacketSpringDetailUserViewHolder redPacketSpringDetailUserViewHolder = this.a;
                        TimonTransmit.android_view_View_post(redPacketSpringDetailUserViewHolder.p2(), new RunnableC2185281AXr(redPacketSpringDetailUserViewHolder));
                        return;
                    }
                    ((View) this.a.i.getValue()).setVisibility(8);
                }
            }, -1, -1, "ImFrescoHelper.loadBitmapLighten");
        } else {
            ((View) this.i.getValue()).setVisibility(8);
        }
        TimonTransmit.android_view_View_post(p2(), new RunnableC2185281AXr(this));
    }

    @Override // X.AbstractC1829010xaS
    public final void i2(InterfaceC1829040xaV data, Integer num) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(data, "data");
        k2((C2185261AXp) data);
    }

    @Override // X.AbstractC1829010xaS
    public final void j2(InterfaceC1829040xaV data, Integer num, List<Object> payloads) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        k2((C2185261AXp) data);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.itemView, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.start();
    }

    @Override // X.AbstractC1829010xaS
    public final void h2(String str, boolean z, boolean z2, InterfaceC1032500crl interfaceC1032500crl) {
        this.f10303m = str;
    }
}
