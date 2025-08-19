package kotlin.jvm.internal;

import X.C1382170lxk;
import X.C1734970v8m;
import X.C1735060v8v;
import X.C1783520wP5;
import X.C19910712oY;
import X.C1AT8;
import X.C1B01;
import X.C1B03;
import X.C2183871ASg;
import X.C2183891ASi;
import X.C568760MCh;
import android.animation.Animator;
import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.fund.redpacket.def.VideoRedPacketStatus;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfo;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfoResponse;
import com.ss.android.ugc.aweme.fund.redpacket.videoredpacket.FeedVideoRedPacketPresenter;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.service.ILightInteractionService;
import com.ss.android.ugc.aweme.interaction.api.clonex.CloneXVirtualAvatarSettings;
import com.ss.android.ugc.aweme.miniluna.vip.view.Popup;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.android.editor.base.EditorSDK;
import com.ss.ugc.android.editor.components.album.data.model.MediaItem;
import com.ss.ugc.android.editor.components.album.preview.view.VideoPreView;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public class ALambdaS621S0200000_46 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS621S0200000_46(C2183871ASg c2183871ASg, ViewGroup viewGroup, int i) {
        super(2);
        this.$t = i;
        this.l1 = c2183871ASg;
        this.l0 = viewGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS621S0200000_46(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2, Ref.LongRef longRef) {
        super(2);
        this.$t = longRef;
        this.l0 = objectRef;
        this.l1 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS621S0200000_46(C1B03 c1b03, C1B03<Popup> c1b032, Popup popup) {
        super(2);
        this.$t = popup;
        this.l1 = c1b03;
        this.l0 = c1b032;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS621S0200000_46(FeedVideoRedPacketPresenter feedVideoRedPacketPresenter, RedPacketInfoResponse redPacketInfoResponse, int i) {
        super(2);
        this.$t = i;
        this.l1 = feedVideoRedPacketPresenter;
        this.l0 = redPacketInfoResponse;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS621S0200000_46 aLambdaS621S0200000_46, Object obj, Object obj2) {
        long dueTime;
        RedPacketInfo redPacketInfo = (RedPacketInfo) obj2;
        if (!((Boolean) obj).booleanValue()) {
            ((FeedVideoRedPacketPresenter) aLambdaS621S0200000_46.l1).Y((RedPacketInfoResponse) aLambdaS621S0200000_46.l0);
        } else if (redPacketInfo == null) {
            ((FeedVideoRedPacketPresenter) aLambdaS621S0200000_46.l1).W(false);
        } else {
            ((FeedVideoRedPacketPresenter) aLambdaS621S0200000_46.l1).W(false);
            if (redPacketInfo.isAllReceived()) {
                dueTime = redPacketInfo.getAllReceivedTime();
            } else if (redPacketInfo.isOverDue()) {
                dueTime = redPacketInfo.getDueTime();
            } else {
                dueTime = 0;
            }
            ((FeedVideoRedPacketPresenter) aLambdaS621S0200000_46.l1).f0(redPacketInfo);
            FeedVideoRedPacketPresenter feedVideoRedPacketPresenter = (FeedVideoRedPacketPresenter) aLambdaS621S0200000_46.l1;
            VideoRedPacketStatus videoRedPacketStatus = feedVideoRedPacketPresenter.g;
            String limitText = redPacketInfo.getLimitText();
            if (limitText == null) {
                limitText = "";
            }
            feedVideoRedPacketPresenter.d0(videoRedPacketStatus, dueTime, limitText);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.1B0G] */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS621S0200000_46 aLambdaS621S0200000_46, Object obj, Object obj2) {
        Popup success = (Popup) obj;
        C19910712oY result = (C19910712oY) obj2;
        Intrinsics.checkNotNullParameter(success, "success");
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.LIZ) {
            C1B03 c1b03 = (C1B03) aLambdaS621S0200000_46.l1;
            T t2 = c1b03.LIZIZ;
            if (t2 != 0) {
                c1b03.LIZJ(t2, true, C1B01.LIZJ);
            }
            final C1B03 c1b032 = (C1B03) aLambdaS621S0200000_46.l1;
            final T t3 = (T) aLambdaS621S0200000_46.l0;
            c1b032.LIZIZ = t3;
            t3.LJI.LJII(t3);
            TimonTransmit.android_view_View_post(t3.LJI(), new Runnable() { // from class: X.1B05
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Popup popup = t3;
                    popup.LJI.LIZJ(popup);
                    if (t3.LIZJ.getValue() == null) {
                        Popup popup2 = t3;
                        popup2.LJI.LIZLLL(popup2);
                        c1b032.LJ(t3);
                        Popup popup3 = t3;
                        popup3.LJI.LJ(popup3, false);
                        return;
                    }
                    Animator animator = (Animator) t3.LIZJ.getValue();
                    if (animator != null) {
                        final Popup popup4 = t3;
                        final C1B03<Popup> c1b033 = c1b032;
                        TimonTransmit.android_animation_Animator_addListener(animator, new AbstractC2013407nt() { // from class: X.1B0A
                            public DelegateAnimatorListener _d_p;

                            @Override // X.AbstractC2013407nt
                            public final void LIZLLL() {
                                Popup popup5 = popup4;
                                popup5.LJI.LIZLLL(popup5);
                            }

                            @Override // X.AbstractC2013407nt
                            public final void LIZ() {
                                Popup popup5 = popup4;
                                popup5.LJI.LJ(popup5, true);
                            }

                            @Override // X.AbstractC2013407nt
                            public final void LIZIZ() {
                                c1b033.LJ(popup4);
                                Popup popup5 = popup4;
                                popup5.LJI.LJ(popup5, false);
                            }
                        });
                        animator.start();
                    }
                }
            });
        } else {
            C1B03 c1b033 = (C1B03) aLambdaS621S0200000_46.l1;
            Popup popup = (Popup) aLambdaS621S0200000_46.l0;
            EnsureManager.ensureFalse(result.LIZ);
            ?? r1 = new Object() { // from class: X.1B0G
            };
            c1b033.getClass();
            popup.LJI.LIZIZ(popup, r1);
            ((C1B03) aLambdaS621S0200000_46.l1).LIZLLL((Popup) aLambdaS621S0200000_46.l0, C1B01.LJI);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [X.1AT0, X.1AT8, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS621S0200000_46 aLambdaS621S0200000_46, Object obj, Object obj2) {
        ((Number) obj).intValue();
        MediaItem data = (MediaItem) obj2;
        Intrinsics.checkNotNullParameter(data, "data");
        int i = C568760MCh.LIZ[data.a.ordinal()];
        if (i != 1) {
            if (i == 2) {
                C2183871ASg c2183871ASg = (C2183871ASg) aLambdaS621S0200000_46.l1;
                ViewGroup content = (ViewGroup) aLambdaS621S0200000_46.l0;
                c2183871ASg.getClass();
                Intrinsics.checkNotNullParameter(content, "content");
                Context context = content.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                VideoPreView videoPreView = new VideoPreView(context, c2183871ASg.LIZIZ, c2183871ASg.LIZJ);
                videoPreView.LJII();
                videoPreView.LJI(data);
                return videoPreView;
            }
            throw new NoWhenBranchMatchedException();
        }
        C2183871ASg c2183871ASg2 = (C2183871ASg) aLambdaS621S0200000_46.l1;
        ViewGroup content2 = (ViewGroup) aLambdaS621S0200000_46.l0;
        c2183871ASg2.getClass();
        Intrinsics.checkNotNullParameter(content2, "content");
        final Context context2 = content2.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        final LifecycleOwner lifecycleOwner = c2183871ASg2.LIZIZ;
        final C2183891ASi c2183891ASi = c2183871ASg2.LIZJ;
        ?? r4 = new C1AT8(context2, lifecycleOwner, c2183891ASi) { // from class: X.1AT0
            public ImageView LJII;

            public final void LJII() {
                ViewGroup viewGroupLJIIIIZZ = LJIIIIZZ();
                Intrinsics.checkNotNullParameter(viewGroupLJIIIIZZ, "<set-?>");
                this.LIZLLL = viewGroupLJIIIIZZ;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZIZ(), R.id.i2v);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                this.LJII = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            }

            public final ViewGroup LJIIIIZZ() throws Throwable {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZ), R.layout.__res_0x7f0d0f4e, null, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
                return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }

            @Override // X.C1AT8
            public final void LJFF() {
                Uri uri;
                ImageView imageView = this.LJII;
                ImageView imageView2 = null;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("imageView");
                    imageView = null;
                }
                imageView.setVisibility(0);
                Lazy<EditorSDK> lazy = EditorSDK.LIZLLL;
                C0SV7 c0sv7LIZIZ = C723210SIi.LIZ().LIZIZ();
                if (c0sv7LIZIZ != null) {
                    Context context3 = this.LIZ;
                    MediaItem mediaItem = this.LJ;
                    if (mediaItem != null) {
                        uri = mediaItem.d;
                    } else {
                        uri = null;
                    }
                    String strValueOf = String.valueOf(uri);
                    ImageView imageView3 = this.LJII;
                    if (imageView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("imageView");
                    } else {
                        imageView2 = imageView3;
                    }
                    c0sv7LIZIZ.LIZLLL(context3, strValueOf, imageView2, new C0LW2(new C0LW1()));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context2, lifecycleOwner, c2183891ASi);
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                Intrinsics.checkNotNullParameter(c2183891ASi, "materialPreViewModel");
            }
        };
        r4.LJII();
        r4.LJI(data);
        return r4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [T, java.lang.Object, java.lang.String] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS621S0200000_46 aLambdaS621S0200000_46, Object obj, Object obj2) {
        ?? interactionName = (String) obj;
        String uid = (String) obj2;
        Intrinsics.checkNotNullParameter(interactionName, "interactionName");
        Intrinsics.checkNotNullParameter(uid, "uid");
        boolean z = !Intrinsics.areEqual(((Ref.ObjectRef) aLambdaS621S0200000_46.l0).element, (Object) interactionName);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (!z && TimeUnit.MILLISECONDS.toSeconds(jElapsedRealtime - ((Ref.LongRef) aLambdaS621S0200000_46.l1).element) <= RangesKt___RangesKt.coerceAtLeast(1, CloneXVirtualAvatarSettings.LIZ().getLightInteractPeriod())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onInteract time is to shot or not ");
            sb.append(z);
            C1783520wP5.LIZ("CloneXServiceBridgeImpl", StringBuilderCache.release(sb));
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap.put("previous_page", "message");
            linkedHashMap.put("chat_type", "private");
            linkedHashMap.put(PushMessageHelper.MESSAGE_TYPE, "lite_interaction");
            linkedHashMap2.putAll(linkedHashMap);
            ILightInteractionService interactionService = IMProxy.get().getInteractionService();
            C1735060v8v c1735060v8v = new C1735060v8v();
            c1735060v8v.LIZJ(interactionName);
            c1735060v8v.LJIILIIL(uid);
            String str = null;
            C1734970v8m c1734970v8m = new C1734970v8m(str, str, 7);
            c1734970v8m.LIZIZ = "friends_avatar_detail";
            c1734970v8m.LIZ = "avatar_lite_interaction";
            c1734970v8m.LIZJ = linkedHashMap;
            c1734970v8m.LIZLLL = linkedHashMap2;
            c1735060v8v.LJI(c1734970v8m);
            c1735060v8v.LJII(new C1382170lxk(false, 2));
            interactionService.LIZJ(c1735060v8v.LIZ());
            ((Ref.LongRef) aLambdaS621S0200000_46.l1).element = jElapsedRealtime;
            ((Ref.ObjectRef) aLambdaS621S0200000_46.l0).element = interactionName;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [T, java.lang.Object, java.lang.String] */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS621S0200000_46 aLambdaS621S0200000_46, Object obj, Object obj2) {
        ?? interactionName = (String) obj;
        String uid = (String) obj2;
        Intrinsics.checkNotNullParameter(interactionName, "interactionName");
        Intrinsics.checkNotNullParameter(uid, "uid");
        boolean z = !Intrinsics.areEqual(((Ref.ObjectRef) aLambdaS621S0200000_46.l0).element, (Object) interactionName);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (!z && TimeUnit.MILLISECONDS.toSeconds(jElapsedRealtime - ((Ref.LongRef) aLambdaS621S0200000_46.l1).element) <= RangesKt___RangesKt.coerceAtLeast(1, CloneXVirtualAvatarSettings.LIZ().getLightInteractPeriod())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onInteract time is to shot or not ");
            sb.append(z);
            C1783520wP5.LIZ("CloneXServiceBridgeImpl", StringBuilderCache.release(sb));
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap.put("previous_page", "message");
            linkedHashMap.put("chat_type", "private");
            linkedHashMap.put(PushMessageHelper.MESSAGE_TYPE, "lite_interaction");
            linkedHashMap2.putAll(linkedHashMap);
            ILightInteractionService interactionService = IMProxy.get().getInteractionService();
            C1735060v8v c1735060v8v = new C1735060v8v();
            c1735060v8v.LIZJ(interactionName);
            c1735060v8v.LJIILIIL(uid);
            String str = null;
            C1734970v8m c1734970v8m = new C1734970v8m(str, str, 7);
            c1734970v8m.LIZIZ = "friends_avatar_detail";
            c1734970v8m.LIZ = "avatar_lite_interaction";
            c1734970v8m.LIZJ = linkedHashMap;
            c1734970v8m.LIZLLL = linkedHashMap2;
            c1735060v8v.LJI(c1734970v8m);
            c1735060v8v.LJII(new C1382170lxk(false, 2));
            interactionService.LIZJ(c1735060v8v.LIZ());
            ((Ref.LongRef) aLambdaS621S0200000_46.l1).element = jElapsedRealtime;
            ((Ref.ObjectRef) aLambdaS621S0200000_46.l0).element = interactionName;
        }
        return Unit.INSTANCE;
    }
}
