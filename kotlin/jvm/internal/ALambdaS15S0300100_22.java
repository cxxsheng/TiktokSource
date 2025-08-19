package kotlin.jvm.internal;

import X.C1EWD;
import X.C786380UmH;
import X.C922990a18;
import X.C938800aQd;
import X.InterfaceC787010UnI;
import Y.AObjectS160S0100000_22;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Part;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExtendArea;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.familiar.friends_story.logic.StoryFlowLiveLogic;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.LivePlayerWidget;
import com.ss.android.ugc.aweme.feed.widget.extendarea.view.GoldTaskPlatformExtendAreaView;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateManagerV2;
import com.ss.android.ugc.aweme.live.feedpage.UserLiveStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.SocialLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public class ALambdaS15S0300100_22 extends Lambda implements Function1 {
    public final int $t;
    public long j3;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS15S0300100_22 aLambdaS15S0300100_22, Object obj) {
        int iLJL;
        UserLiveStatus status = (UserLiveStatus) obj;
        Intrinsics.checkNotNullParameter(status, "status");
        SocialLog socialLog = SocialLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCheckLiveStatus: ");
        sb.append(aLambdaS15S0300100_22.j3);
        socialLog.LIZLLL("LiveLogic", StringBuilderCache.release(sb));
        if (status.LIZLLL() == aLambdaS15S0300100_22.j3 && (((User) aLambdaS15S0300100_22.l0).roomId != status.LIZJ() || ((User) aLambdaS15S0300100_22.l0).liveStatus != status.getLiveStatus())) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onLiveStatusChanged: ");
            sb2.append(((Aweme) aLambdaS15S0300100_22.l1).getAid());
            sb2.append(", user ");
            sb2.append(((User) aLambdaS15S0300100_22.l0).getUid());
            sb2.append(" = ");
            sb2.append(aLambdaS15S0300100_22.j3);
            socialLog.LIZLLL("LiveLogic", StringBuilderCache.release(sb2));
            String eventType = ((StoryFlowLiveLogic) aLambdaS15S0300100_22.l2).b.getEventType();
            InterfaceC787010UnI interfaceC787010UnILIZIZ = C786380UmH.LIZIZ();
            StoryFlowLiveLogic storyFlowLiveLogic = (StoryFlowLiveLogic) aLambdaS15S0300100_22.l2;
            Aweme aweme = (Aweme) aLambdaS15S0300100_22.l1;
            storyFlowLiveLogic.getClass();
            if (eventType != null && aweme != null) {
                iLJL = LiveOuterService.LLLLLLIL().LJL(aweme, eventType);
            } else {
                iLJL = 0;
            }
            ((LiveStateManagerV2) interfaceC787010UnILIZIZ).LJIIJ(iLJL, aLambdaS15S0300100_22.j3);
            C938800aQd c938800aQd = ((StoryFlowLiveLogic) aLambdaS15S0300100_22.l2).c;
            if (c938800aQd != null) {
                c938800aQd.a.setValue(status);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS15S0300100_22 aLambdaS15S0300100_22, Object obj) {
        ViewGroup.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        Object renderView;
        int left;
        IRenderView renderView2;
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            LivePlayerWidget livePlayerWidget = (LivePlayerWidget) aLambdaS15S0300100_22.l2;
            if (livePlayerWidget.context != null) {
                livePlayerWidget.Vj();
                ((LivePlayerWidget) aLambdaS15S0300100_22.l2).f10145Y = new ImageView(((LivePlayerWidget) aLambdaS15S0300100_22.l2).context);
                LivePlayerWidget livePlayerWidget2 = (LivePlayerWidget) aLambdaS15S0300100_22.l2;
                ImageView imageView = livePlayerWidget2.f10145Y;
                int width = ((IRenderView) aLambdaS15S0300100_22.l1).getWidth();
                int height = ((IRenderView) aLambdaS15S0300100_22.l1).getHeight();
                if (livePlayerWidget2.context != null) {
                    LivePlayerView livePlayerView = livePlayerWidget2.f7909t;
                    View view = null;
                    if (livePlayerView != null && (renderView2 = livePlayerView.getRenderView()) != null) {
                        layoutParams = renderView2.getLayoutParams();
                    } else {
                        layoutParams = null;
                    }
                    if (!(layoutParams instanceof FrameLayout.LayoutParams) || (layoutParams2 = (FrameLayout.LayoutParams) layoutParams) == null) {
                        layoutParams2 = new FrameLayout.LayoutParams(width, height);
                    }
                    FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(width, height);
                    layoutParams3.gravity = layoutParams2.gravity;
                    layoutParams3.leftMargin = layoutParams2.leftMargin;
                    layoutParams3.topMargin = layoutParams2.topMargin;
                    layoutParams3.rightMargin = layoutParams2.rightMargin;
                    layoutParams3.bottomMargin = layoutParams2.bottomMargin;
                    if (imageView != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams3);
                    }
                    LivePlayerView livePlayerView2 = livePlayerWidget2.f7909t;
                    if (livePlayerView2 != null) {
                        renderView = livePlayerView2.getRenderView();
                    } else {
                        renderView = null;
                    }
                    if (renderView instanceof View) {
                        view = (View) renderView;
                    }
                    int top = 0;
                    if (imageView != null) {
                        if (view != null) {
                            left = view.getLeft();
                        } else {
                            left = 0;
                        }
                        imageView.setLeft(left);
                        if (view != null) {
                            top = view.getTop();
                        }
                        imageView.setTop(top);
                        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                        imageView.setImageBitmap(bitmap);
                    }
                    LivePlayerView livePlayerView3 = livePlayerWidget2.f7909t;
                    if (livePlayerView3 != null) {
                        livePlayerView3.addView(imageView, -1);
                    }
                    if (imageView != null) {
                        TimonTransmit.android_view_View_post(imageView, new Runnable() { // from class: X.0ZMS
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                            }
                        });
                    }
                }
                MutableLiveData<Boolean> surfaceReadyFirstFrameRender = ((ILivePlayerClient) aLambdaS15S0300100_22.l0).getEventHub().getSurfaceReadyFirstFrameRender();
                if (surfaceReadyFirstFrameRender != null) {
                    surfaceReadyFirstFrameRender.observe(((ILivePlayerClient) aLambdaS15S0300100_22.l0).getLifecycleOwner(), new AObjectS160S0100000_22((LivePlayerWidget) aLambdaS15S0300100_22.l2, 227));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS15S0300100_22 aLambdaS15S0300100_22, Object obj) {
        String strRelease;
        String strValueOf;
        String strValueOf2;
        List<Part> midPart;
        Part part;
        Long l = (Long) obj;
        long j = aLambdaS15S0300100_22.j3;
        Intrinsics.checkNotNull(l);
        long jLongValue = j - l.longValue();
        long j2 = 3600;
        long j3 = jLongValue / j2;
        long j4 = jLongValue - (j2 * j3);
        long j5 = 60;
        long j6 = j4 / j5;
        long j7 = j4 % j5;
        if (j3 == 0) {
            strRelease = "";
        } else if (1 <= j3 && j3 < 10) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('0');
            sb.append(j3);
            sb.append(':');
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(j3);
            sb2.append(':');
            strRelease = StringBuilderCache.release(sb2);
        }
        if (j6 < 10) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append('0');
            sb3.append(j6);
            strValueOf = StringBuilderCache.release(sb3);
        } else {
            strValueOf = String.valueOf(j6);
        }
        if (j7 < 10) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append('0');
            sb4.append(j7);
            strValueOf2 = StringBuilderCache.release(sb4);
        } else {
            strValueOf2 = String.valueOf(j7);
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(strRelease);
        sb5.append(strValueOf);
        sb5.append(':');
        sb5.append(strValueOf2);
        String strRelease2 = StringBuilderCache.release(sb5);
        String tagString = ((GoldTaskPlatformExtendAreaView) aLambdaS15S0300100_22.l2).getTagString();
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("countDown time is: ");
        sb6.append(strRelease2);
        C1EWD.LIZJ(4, tagString, StringBuilderCache.release(sb6));
        TextView textView = (TextView) aLambdaS15S0300100_22.l1;
        if (textView != null) {
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append((String) ((List) aLambdaS15S0300100_22.l0).get(0));
            sb7.append(strRelease2);
            sb7.append((String) ((List) aLambdaS15S0300100_22.l0).get(2));
            textView.setText(StringBuilderCache.release(sb7));
        }
        PreviewExtendArea mExtendData = ((GoldTaskPlatformExtendAreaView) aLambdaS15S0300100_22.l2).getMExtendData();
        if (mExtendData != null && (midPart = mExtendData.getMidPart()) != null && (part = midPart.get(2)) != null) {
            TextView textView2 = (TextView) aLambdaS15S0300100_22.l1;
            GoldTaskPlatformExtendAreaView goldTaskPlatformExtendAreaView = (GoldTaskPlatformExtendAreaView) aLambdaS15S0300100_22.l2;
            if (textView2 != null) {
                Context context = goldTaskPlatformExtendAreaView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                textView2.setTextColor(C922990a18.LIZJ(context, part));
            }
        }
        if ((aLambdaS15S0300100_22.j3 - l.longValue()) - 1 == 0) {
            ((GoldTaskPlatformExtendAreaView) aLambdaS15S0300100_22.l2).setContentVisible(false);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS15S0300100_22(LivePlayerWidget livePlayerWidget, long j, IRenderView iRenderView, ILivePlayerClient iLivePlayerClient, int i) {
        super(1);
        this.$t = i;
        this.l2 = livePlayerWidget;
        this.j3 = j;
        this.l1 = iRenderView;
        this.l0 = iLivePlayerClient;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS15S0300100_22(long j, User user, Aweme aweme, StoryFlowLiveLogic storyFlowLiveLogic, int i) {
        super(1);
        this.$t = i;
        this.j3 = j;
        this.l0 = user;
        this.l1 = aweme;
        this.l2 = storyFlowLiveLogic;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS15S0300100_22) (LINE:84148227) kotlin.jvm.internal.ALambdaS15S0300100_22.j3 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS15S0300100_22) (LINE:84148229) kotlin.jvm.internal.ALambdaS15S0300100_22.l2 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS15S0300100_22, kotlin.jvm.internal.Lambda] */
    public ALambdaS15S0300100_22(long j, long j2, GoldTaskPlatformExtendAreaView goldTaskPlatformExtendAreaView, TextView textView, List<String> list) {
        long j3;
        Object obj;
        lambda.$t = list;
        lambda.j3 = j3;
        lambda.l2 = obj;
        lambda.l1 = goldTaskPlatformExtendAreaView;
        lambda.l0 = textView;
        ?? lambda = new Lambda(1);
    }
}
