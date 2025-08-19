package kotlin.jvm.internal;

import X.C0R2L;
import X.C1694610u5g;
import X.C16EO;
import X.C1972707hK;
import X.C21618419cJ;
import X.C2178508Yq;
import X.C2185408aX;
import X.C385390Ex4;
import Y.ACListenerS42S0100000_4;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.kmp.live.bean.feed.FeedItem;
import com.bytedance.kmp.live.ug.livetab.skylight.operation.vm.OperationPageViewModel$enterByFeedAction$1$1;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.JavaOnlyMap;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.cocreate.modules.FeedCocreatorsNewStyleThreePresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.follow_shoot.BaseToolsDetailFragment;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.presenter.CollectPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.newdetail.component.feed.coi.PoiCoiGridFlowFeedView;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes45.dex */
public class ALambdaS993S0100000_4 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            case 4:
                return invoke$4(this, obj, obj2, obj3);
            case 5:
                return invoke$5(this, obj, obj2, obj3);
            case 6:
                return invoke$6(this, obj, obj2, obj3);
            case 7:
                return invoke$7(this, obj, obj2, obj3);
            case 8:
                return invoke$8(this, obj, obj2, obj3);
            case 9:
                return invoke$9(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS993S0100000_4(C0R2L c0r2l, int i) {
        super(3);
        this.$t = i;
        this.l0 = c0r2l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS993S0100000_4(C2185408aX c2185408aX, int i) {
        super(3);
        this.$t = i;
        this.l0 = c2185408aX;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS993S0100000_4(PoiCoiGridFlowFeedView poiCoiGridFlowFeedView, int i) {
        super(3);
        this.$t = i;
        this.l0 = poiCoiGridFlowFeedView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS993S0100000_4(FeedCocreatorsNewStyleThreePresenter feedCocreatorsNewStyleThreePresenter, int i) {
        super(3);
        this.$t = i;
        this.l0 = feedCocreatorsNewStyleThreePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS993S0100000_4(CallContext callContext, int i) {
        super(3);
        this.$t = i;
        this.l0 = callContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS993S0100000_4(C385390Ex4 c385390Ex4, int i) {
        super(3);
        this.$t = i;
        this.l0 = c385390Ex4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS993S0100000_4(CollectPresenter collectPresenter, int i) {
        super(3);
        this.$t = i;
        this.l0 = collectPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS993S0100000_4(BaseToolsDetailFragment baseToolsDetailFragment, int i) {
        super(3);
        this.$t = i;
        this.l0 = baseToolsDetailFragment;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS993S0100000_4 aLambdaS993S0100000_4, Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj2).intValue();
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        Intrinsics.checkNotNullParameter((View) obj, "<unused var>");
        return Boolean.valueOf(((BaseToolsDetailFragment) aLambdaS993S0100000_4.l0).onStateChanged(iIntValue, zBooleanValue));
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS993S0100000_4 aLambdaS993S0100000_4, Object obj, Object obj2, Object obj3) {
        String eventName = (String) obj;
        Map map = (Map) obj2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        try {
            ((CallContext) aLambdaS993S0100000_4.l0).sendJsEvent(eventName, map);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.j.met1.PostLiveLifeMsgMethod$invoke$result$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS993S0100000_4 aLambdaS993S0100000_4, Object obj, Object obj2, Object obj3) {
        String eventName = (String) obj;
        Map map = (Map) obj2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        try {
            ((CallContext) aLambdaS993S0100000_4.l0).sendJsEvent(eventName, JavaOnlyMap.from(map));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.j.met1.RegisterLiveLifeMsgCenterMethod$invoke$result$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS993S0100000_4 aLambdaS993S0100000_4, Object obj, Object obj2, Object obj3) {
        String eventName = (String) obj;
        Map map = (Map) obj2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        try {
            ((CallContext) aLambdaS993S0100000_4.l0).sendJsEvent(eventName, map);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.j.met1.UnRegisterLiveLifeMsgCenterMethod$invoke$result$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS993S0100000_4 aLambdaS993S0100000_4, Object obj, Object obj2, Object obj3) {
        View view = (View) obj;
        int iIntValue = ((Number) obj2).intValue();
        int iIntValue2 = ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(view, "view");
        if (iIntValue > 0) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            int i = ((PoiCoiGridFlowFeedView) aLambdaS993S0100000_4.l0).M;
            layoutParams.width = i;
            layoutParams.height = (iIntValue2 * i) / iIntValue;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            view.requestLayout();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS993S0100000_4 aLambdaS993S0100000_4, Object obj, Object obj2, Object obj3) {
        TextView title = (TextView) obj;
        TextView desc = (TextView) obj2;
        TextView button = (TextView) obj3;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(button, "button");
        title.setText(R.string.__res_0x7f11b48d);
        desc.setText(R.string.__res_0x7f11b489);
        button.setText(R.string.__res_0x7f11b495);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS42S0100000_4((C0R2L) aLambdaS993S0100000_4.l0, 522));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS993S0100000_4 aLambdaS993S0100000_4, Object obj, Object obj2, Object obj3) {
        FeedItem feedItem = (FeedItem) obj;
        int iIntValue = ((Number) obj2).intValue();
        Map extra = (Map) obj3;
        Intrinsics.checkNotNullParameter(feedItem, "feedItem");
        Intrinsics.checkNotNullParameter(extra, "extra");
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(extra.size()));
        for (Map.Entry entry : extra.entrySet()) {
            linkedHashMap.put(entry.getKey(), entry.getValue().toString());
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new OperationPageViewModel$enterByFeedAction$1$1(feedItem, (C385390Ex4) aLambdaS993S0100000_4.l0, iIntValue, linkedHashMap, null), 3, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS993S0100000_4 aLambdaS993S0100000_4, Object obj, Object obj2, Object obj3) {
        String uid = (String) obj;
        long jLongValue = ((Number) obj2).longValue();
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (zBooleanValue) {
            C21618419cJ.LJIILIIL(((FeedCocreatorsNewStyleThreePresenter) aLambdaS993S0100000_4.l0).LJJIJLIJ(), uid);
            AsyncQuery asyncQueryLJJJJLL = ((FeedCocreatorsNewStyleThreePresenter) aLambdaS993S0100000_4.l0).LJJJJLL();
            if (asyncQueryLJJJJLL != null) {
                asyncQueryLJJJJLL.LJJ(new ALambdaS835S0100000_4((FeedCocreatorsNewStyleThreePresenter) aLambdaS993S0100000_4.l0, CameraPositionSearchWaitTime.DEFAULT));
            }
        } else {
            Aweme awemeLJJIJLIJ = ((FeedCocreatorsNewStyleThreePresenter) aLambdaS993S0100000_4.l0).LJJIJLIJ();
            if (awemeLJJIJLIJ != null) {
                FeedCocreatorsNewStyleThreePresenter feedCocreatorsNewStyleThreePresenter = (FeedCocreatorsNewStyleThreePresenter) aLambdaS993S0100000_4.l0;
                C21618419cJ.LJIIZILJ(awemeLJJIJLIJ, uid, jLongValue, null, 24);
                AsyncQuery asyncQueryLJJJJLL2 = feedCocreatorsNewStyleThreePresenter.LJJJJLL();
                if (asyncQueryLJJJJLL2 != null) {
                    asyncQueryLJJJJLL2.LJJ(new ALambdaS529S0200000_4(feedCocreatorsNewStyleThreePresenter, awemeLJJIJLIJ, 33));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS993S0100000_4 aLambdaS993S0100000_4, Object obj, Object obj2, Object obj3) {
        EventMapBuilder setAwemeDefaultMob = (EventMapBuilder) obj;
        ((Boolean) obj2).booleanValue();
        Aweme aweme = (Aweme) obj3;
        Intrinsics.checkNotNullParameter(setAwemeDefaultMob, "$this$setAwemeDefaultMob");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        LandscapeFeedItem landscapeFeedItem = ((CollectPresenter) aLambdaS993S0100000_4.l0).v;
        if (landscapeFeedItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedModel");
            landscapeFeedItem = null;
        }
        setAwemeDefaultMob.appendParam("is_landscape_first", landscapeFeedItem.isFirst() ? 1 : 0);
        setAwemeDefaultMob.appendParam("is_landscape_status", 1);
        setAwemeDefaultMob.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(aweme)));
        setAwemeDefaultMob.appendParam(C1694610u5g.LIZIZ.LJIILL(aweme));
        setAwemeDefaultMob.appendParam((HashMap<? extends String, ? extends String>) ((CollectPresenter) aLambdaS993S0100000_4.l0).LLJLILLLLZIIL());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS993S0100000_4 aLambdaS993S0100000_4, Object obj, Object obj2, Object obj3) {
        String text = (String) obj;
        CharSequence suffix = (CharSequence) obj2;
        int iIntValue = ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
        C2185408aX c2185408aX = (C2185408aX) aLambdaS993S0100000_4.l0;
        for (C2178508Yq c2178508Yq : (List) c2185408aX.LJII.getValue()) {
            int i = c2178508Yq.LIZ + iIntValue;
            int i2 = c2178508Yq.LIZIZ + iIntValue;
            final View.OnClickListener onClickListener = c2178508Yq.LJ;
            if (onClickListener != null) {
                spannableStringBuilder.setSpan(new ClickableSpan(onClickListener) { // from class: X.08V9
                    public final View.OnClickListener a;

                    {
                        Intrinsics.checkNotNullParameter(onClickListener, "listener");
                        this.a = onClickListener;
                    }

                    @Override // android.text.style.ClickableSpan
                    public final void onClick(View widget) {
                        Intrinsics.checkNotNullParameter(widget, "widget");
                        this.a.onClick(widget);
                    }

                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public final void updateDrawState(TextPaint ds) {
                        Intrinsics.checkNotNullParameter(ds, "ds");
                        ds.setUnderlineText(false);
                    }
                }, i, i2, 33);
                c2185408aX.LIZ.setMovementMethod(LinkMovementMethod.getInstance());
            }
            Integer num = c2178508Yq.LIZJ;
            if (num != null) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(num.intValue()), i, i2, 33);
            }
            Integer num2 = c2178508Yq.LIZLLL;
            if (num2 != null) {
                spannableStringBuilder.setSpan(new StyleSpan(num2.intValue()), i, i2, 33);
            }
        }
        return spannableStringBuilder;
    }
}
