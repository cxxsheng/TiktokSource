package kotlin.jvm.internal;

import X.AbstractC2063307vw;
import X.C03B7;
import X.C08QP;
import X.C09HW;
import X.C10793043w;
import X.C1359880lNn;
import X.C2063207vv;
import X.C2063407vx;
import X.C2063507vy;
import X.C2220108g8;
import X.C2371109As;
import X.C819590Vyk;
import X.ViewOnClickListenerC2370609An;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.back_ground_play.helper.PlaybackMode;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2.LandscapeBgPlayPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2.PlaybackModePresenter;
import com.ss.android.ugc.aweme.lvideo.theater.newui.presenter.TheaterTitlePresenter;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.avatar.request.AvatarDiggResponse;
import com.ss.android.ugc.aweme.recuser.core.api.resp.RecommendList;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes45.dex */
public class ALambdaS110S0101000_4 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS110S0101000_4(int i, ViewOnClickListenerC2370609An viewOnClickListenerC2370609An, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = viewOnClickListenerC2370609An;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS110S0101000_4(int i, Context context, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS110S0101000_4(int i, Ref.BooleanRef booleanRef, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = booleanRef;
    }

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
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS110S0101000_4 aLambdaS110S0101000_4, Object obj) {
        int i;
        Throwable th = (Throwable) obj;
        if (aLambdaS110S0101000_4.i1 == 1) {
            i = R.string.__res_0x7f112497;
        } else {
            i = R.string.__res_0x7f11b4dc;
        }
        C819590Vyk.LJFF((Context) aLambdaS110S0101000_4.l0, th, i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS110S0101000_4 aLambdaS110S0101000_4, Object obj) {
        if (((Number) obj).intValue() == aLambdaS110S0101000_4.i1) {
            ((Ref.BooleanRef) aLambdaS110S0101000_4.l0).element = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS110S0101000_4 aLambdaS110S0101000_4, Object obj) {
        if (((Number) obj).intValue() == aLambdaS110S0101000_4.i1) {
            ((Ref.BooleanRef) aLambdaS110S0101000_4.l0).element = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS110S0101000_4 aLambdaS110S0101000_4, Object obj) {
        ((Map) aLambdaS110S0101000_4.l0).put(Integer.valueOf(aLambdaS110S0101000_4.i1), new MutableLiveData(C2063407vx.LIZ));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS110S0101000_4 aLambdaS110S0101000_4, Object obj) {
        ((Function1) aLambdaS110S0101000_4.l0).invoke(Boolean.FALSE);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invokePassiveSettingSwitchRemote 2 ");
        sb.append(aLambdaS110S0101000_4.i1);
        sb.append(" failed: ");
        sb.append((Throwable) obj);
        ALog.e("MDRManager", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS110S0101000_4 aLambdaS110S0101000_4, Object obj) {
        RecommendList recommendList = (RecommendList) obj;
        LiveData liveData = (LiveData) ((Map) aLambdaS110S0101000_4.l0).get(Integer.valueOf(aLambdaS110S0101000_4.i1));
        if (liveData != null) {
            Intrinsics.checkNotNull(recommendList);
            liveData.setValue(new C2063507vy(recommendList));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS110S0101000_4 aLambdaS110S0101000_4, Object obj) {
        Throwable th = (Throwable) obj;
        LiveData liveData = (LiveData) ((Map) aLambdaS110S0101000_4.l0).get(Integer.valueOf(aLambdaS110S0101000_4.i1));
        if (liveData != null) {
            Intrinsics.checkNotNull(th);
            liveData.setValue(new C2063207vv(th));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS110S0101000_4 aLambdaS110S0101000_4, Object obj) {
        C03B7 trackModel = (C03B7) obj;
        Intrinsics.checkNotNullParameter(trackModel, "$this$trackModel");
        String aid = ((Aweme) aLambdaS110S0101000_4.l0).getAid();
        if (aid == null) {
            aid = "";
        }
        trackModel.LIZJ(aid, "group_id", false, "default");
        trackModel.LIZJ(Integer.valueOf(aLambdaS110S0101000_4.i1), "rank", false, "default");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS110S0101000_4 aLambdaS110S0101000_4, Object obj) {
        if (aLambdaS110S0101000_4.i1 - 1 == ((Number) ((Pair) obj).getSecond()).intValue()) {
            ((C2220108g8) ((RecyclerView.ViewHolder) aLambdaS110S0101000_4.l0)).b.setVisibility(0);
        } else {
            ((C2220108g8) ((RecyclerView.ViewHolder) aLambdaS110S0101000_4.l0)).b.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS110S0101000_4 aLambdaS110S0101000_4, Object obj) {
        Integer num = (Integer) obj;
        int i = aLambdaS110S0101000_4.i1 - 1;
        if (num != null && i == num.intValue()) {
            View view = ((C1359880lNn) ((RecyclerView.ViewHolder) aLambdaS110S0101000_4.l0)).c;
            if (view != null) {
                view.setVisibility(0);
            }
        } else {
            View view2 = ((C1359880lNn) ((RecyclerView.ViewHolder) aLambdaS110S0101000_4.l0)).c;
            if (view2 != null) {
                view2.setVisibility(8);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS110S0101000_4 aLambdaS110S0101000_4, Object obj) {
        Integer num = (Integer) obj;
        int i = aLambdaS110S0101000_4.i1 - 1;
        if (num != null && i == num.intValue()) {
            ((C2220108g8) ((RecyclerView.ViewHolder) aLambdaS110S0101000_4.l0)).b.setVisibility(0);
        } else {
            ((C2220108g8) ((RecyclerView.ViewHolder) aLambdaS110S0101000_4.l0)).b.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS110S0101000_4 aLambdaS110S0101000_4, Object obj) {
        Integer num = (Integer) obj;
        int i = aLambdaS110S0101000_4.i1 - 1;
        if (num != null && i == num.intValue()) {
            ((C08QP) ((RecyclerView.ViewHolder) aLambdaS110S0101000_4.l0)).b.setVisibility(0);
        } else {
            ((C08QP) ((RecyclerView.ViewHolder) aLambdaS110S0101000_4.l0)).b.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS110S0101000_4 aLambdaS110S0101000_4, Object obj) {
        String uid;
        if (((AvatarDiggResponse) obj).status_code == 0) {
            boolean z = true;
            if (aLambdaS110S0101000_4.i1 != 1) {
                z = false;
            }
            User user = ((ViewOnClickListenerC2370609An) aLambdaS110S0101000_4.l0).b;
            if (user != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            EventBusWrapper.post(new C2371109As(z, uid));
            ((ViewOnClickListenerC2370609An) aLambdaS110S0101000_4.l0).e = false;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS110S0101000_4 aLambdaS110S0101000_4, Object obj) {
        FrameLayout customTail = (FrameLayout) obj;
        Intrinsics.checkNotNullParameter(customTail, "$this$customTail");
        LandscapeBgPlayPresenter landscapeBgPlayPresenter = (LandscapeBgPlayPresenter) aLambdaS110S0101000_4.l0;
        Context context = customTail.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        landscapeBgPlayPresenter.f = new C10793043w(context);
        LandscapeBgPlayPresenter landscapeBgPlayPresenter2 = (LandscapeBgPlayPresenter) aLambdaS110S0101000_4.l0;
        C10793043w c10793043w = landscapeBgPlayPresenter2.f;
        if (c10793043w != null) {
            int i = aLambdaS110S0101000_4.i1;
            customTail.addView(c10793043w, new FrameLayout.LayoutParams(-1, -1));
            List<PlaybackMode> list = landscapeBgPlayPresenter2.e;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                arrayList.add(customTail.getContext().getString(((PlaybackMode) it.next()).getTitleResId()));
            }
            c10793043w.LIZ(arrayList, RangesKt___RangesKt.coerceAtLeast(0, i), new ALambdaS477S0200000_4(landscapeBgPlayPresenter2, customTail, 69));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS110S0101000_4 aLambdaS110S0101000_4, Object obj) {
        FrameLayout customTail = (FrameLayout) obj;
        Intrinsics.checkNotNullParameter(customTail, "$this$customTail");
        Context context = customTail.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C10793043w c10793043w = new C10793043w(context);
        c10793043w.setId(R.id.p7h);
        SceneContextHookUtil.setViewInvokePoint(c10793043w, "com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2.PlaybackModePresenter$onBindInner$1$2.invoke()");
        customTail.addView(c10793043w, new FrameLayout.LayoutParams(-1, -1));
        List<com.ss.android.ugc.aweme.longervideo.landscape.common.PlaybackMode> list = ((PlaybackModePresenter) aLambdaS110S0101000_4.l0).c;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            arrayList.add(customTail.getContext().getString(((com.ss.android.ugc.aweme.longervideo.landscape.common.PlaybackMode) it.next()).getTitleResId()));
        }
        c10793043w.LIZ(arrayList, RangesKt___RangesKt.coerceAtLeast(0, aLambdaS110S0101000_4.i1), new ALambdaS477S0200000_4((PlaybackModePresenter) aLambdaS110S0101000_4.l0, customTail, 71));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS110S0101000_4 aLambdaS110S0101000_4, Object obj) {
        Throwable th = (Throwable) obj;
        if (th instanceof ApiServerException) {
            String errorMsg = ((ApiServerException) th).getErrorMsg();
            if (!TextUtils.isEmpty(errorMsg)) {
                DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), errorMsg).show();
            }
        } else {
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f116d1f).show();
        }
        ViewOnClickListenerC2370609An viewOnClickListenerC2370609An = (ViewOnClickListenerC2370609An) aLambdaS110S0101000_4.l0;
        int i = aLambdaS110S0101000_4.i1;
        viewOnClickListenerC2370609An.a.animate().cancel();
        if (i == 1) {
            viewOnClickListenerC2370609An.a.setImageResource(R.drawable.__res_0x7f084fa3);
            viewOnClickListenerC2370609An.f = false;
        } else {
            viewOnClickListenerC2370609An.a.setImageResource(R.drawable.__res_0x7f084fa2);
            viewOnClickListenerC2370609An.f = true;
        }
        viewOnClickListenerC2370609An.a.setScaleX(1.0f);
        viewOnClickListenerC2370609An.a.setScaleY(1.0f);
        viewOnClickListenerC2370609An.e = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS110S0101000_4 aLambdaS110S0101000_4, Object obj) {
        String string;
        String string2;
        float fLongValue = 1 - (((Long) obj).longValue() / aLambdaS110S0101000_4.i1);
        if (fLongValue > 1.0f) {
            fLongValue = 1.0f;
        } else if (fLongValue < 0.0f) {
            fLongValue = 0.01f;
        }
        int i = (int) (fLongValue * 100);
        if (i > 0 && i < 100) {
            String str = "";
            if (i > 60) {
                FragmentActivity activity = ((TheaterTitlePresenter) aLambdaS110S0101000_4.l0).getFragment().getActivity();
                if (activity != null && (string2 = Integer.valueOf(activity.hashCode()).toString()) != null) {
                    str = string2;
                }
                EventBusWrapper.postUseMainThread(new C09HW(str, true));
                i = 99;
            } else {
                FragmentActivity activity2 = ((TheaterTitlePresenter) aLambdaS110S0101000_4.l0).getFragment().getActivity();
                if (activity2 != null && (string = Integer.valueOf(activity2.hashCode()).toString()) != null) {
                    str = string;
                }
                EventBusWrapper.postUseMainThread(new C09HW(str, false));
            }
            ((TheaterTitlePresenter) aLambdaS110S0101000_4.l0).LLJL(i);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS110S0101000_4(Function1 function1, Function1<? super Boolean, Unit> function12, int i) {
        super(1);
        this.$t = i;
        this.l0 = function1;
        this.i1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS110S0101000_4(Map map, Map<Integer, MutableLiveData<AbstractC2063307vw>> map2, int i) {
        super(1);
        this.$t = i;
        this.l0 = map;
        this.i1 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS110S0101000_4(PlaybackModePresenter playbackModePresenter, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = playbackModePresenter;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS110S0101000_4(LandscapeBgPlayPresenter landscapeBgPlayPresenter, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = landscapeBgPlayPresenter;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS110S0101000_4(ViewOnClickListenerC2370609An viewOnClickListenerC2370609An, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = viewOnClickListenerC2370609An;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS110S0101000_4(Aweme aweme, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = aweme;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS110S0101000_4(int i, RecyclerView.ViewHolder viewHolder, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = viewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS110S0101000_4(int i, TheaterTitlePresenter theaterTitlePresenter, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = theaterTitlePresenter;
    }
}
