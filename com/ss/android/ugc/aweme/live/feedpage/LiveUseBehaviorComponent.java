package com.ss.android.ugc.aweme.live.feedpage;

import X.C084700Di;
import X.C1690660tzJ;
import X.C917690Zsa;
import X.C920120ZwV;
import X.C923650a2C;
import X.C923660a2D;
import X.C923670a2E;
import X.InterfaceC1659530tB6;
import X.InterfaceC21587719Ts;
import Y.AConsumerS109S0100000_22;
import android.app.Activity;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.viewholder.BaseCommonLiveViewHolder;
import io.reactivex.disposables.Disposable;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class LiveUseBehaviorComponent extends AbsFeedComponent implements InterfaceC21587719Ts {
    public final Lazy A;
    public final String j;
    public C923650a2C k;
    public C923650a2C l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11035m;
    public int n;
    public String o;
    public Disposable p;
    public boolean q;
    public int r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public String f11036t;
    public final C917690Zsa u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "LiveUseBehaviorComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDetach() {
        Disposable disposable = this.p;
        if (disposable != null) {
            disposable.dispose();
        }
        this.p = null;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onStop() {
        List<InterfaceC21587719Ts> list;
        VerticalViewPager verticalViewPager = (VerticalViewPager) this.y.getValue();
        if (verticalViewPager != null && (list = verticalViewPager.V2) != null) {
            ((ArrayList) list).remove(this);
        }
        if (C923660a2D.LIZLLL.size() > 0) {
            C923660a2D.LIZIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onStart() {
        VerticalViewPager verticalViewPager = (VerticalViewPager) this.y.getValue();
        if (verticalViewPager != null) {
            verticalViewPager.LJIIJJI(this);
        }
        C923660a2D.LIZJ = ((Number) this.x.getValue()).intValue();
        HashMap<String, String> map = C923660a2D.LIZ;
        map.put(Scene.SCENE_SERVICE, String.valueOf(1));
        map.put("touchSlop", String.valueOf(C923660a2D.LIZJ));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrollStateChanged(int i) {
        C923650a2C c923650a2C;
        if (C923670a2E.LIZIZ) {
            return;
        }
        if (i == 1 && (c923650a2C = this.k) != null) {
            c923650a2C.LJIIJJI = true;
        }
        C923650a2C c923650a2C2 = this.l;
        if (c923650a2C2 != null && i == 0) {
            if (c923650a2C2.LJIIJJI) {
                int i2 = c923650a2C2.LIZ;
                int i3 = this.n;
                if (i2 < i3) {
                    c923650a2C2.LIZ(4);
                } else if (i2 > i3) {
                    c923650a2C2.LIZ(3);
                } else {
                    c923650a2C2.LIZ(1);
                }
            }
            this.l = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        long roomId;
        super.onPageSelected(i);
        Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(this.a.feedDataContext().v3(), i);
        if (aweme != null) {
            this.f11035m = aweme.isLive();
            IRoom liveRoom = aweme.getLiveRoom();
            if (liveRoom != null) {
                roomId = liveRoom.getRoomId();
            } else {
                roomId = 0;
            }
            this.o = String.valueOf(roomId);
        }
        this.n = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveUseBehaviorComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = "LiveUseBehaviorComponent";
        this.o = "0";
        this.r = -1;
        this.s = System.currentTimeMillis();
        this.f11036t = "";
        this.u = new C917690Zsa();
        this.v = LazyKt__LazyJVMKt.lazy((LiveUseBehaviorComponent$mTouchTargetField$2) new Function0<Field>() { // from class: com.ss.android.ugc.aweme.live.feedpage.LiveUseBehaviorComponent$mTouchTargetField$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Field invoke() {
                Object obj;
                try {
                    Field declaredField = ViewGroup.class.getDeclaredField("mFirstTouchTarget");
                    declaredField.setAccessible(true);
                    Result.m1866constructorimpl(declaredField);
                    obj = declaredField;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.fee9.LiveUseBehaviorComponent$mTouchTargetField$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    Object objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                    obj = objCreateFailure;
                }
                boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
                Object obj2 = obj;
                if (zM1872isFailureimpl) {
                    obj2 = null;
                }
                return (Field) obj2;
            }
        });
        this.w = LazyKt__LazyJVMKt.lazy(new Function0<Field>() { // from class: com.ss.android.ugc.aweme.live.feedpage.LiveUseBehaviorComponent$mTouchViewField$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Field invoke() {
                Object obj;
                Field field = (Field) this.this$0.v.getValue();
                Object obj2 = null;
                if (field == null) {
                    return null;
                }
                try {
                    Field declaredField = field.getType().getDeclaredField("child");
                    declaredField.setAccessible(true);
                    Result.m1866constructorimpl(declaredField);
                    obj = declaredField;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.fee9.LiveUseBehaviorComponent$mTouchViewField$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    Object objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                    obj = objCreateFailure;
                }
                if (!Result.m1872isFailureimpl(obj)) {
                    obj2 = obj;
                }
                return (Field) obj2;
            }
        });
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(feedContext, 346));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(feedContext, 330));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 759));
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 758));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        if (this.f11035m && !C923670a2E.LIZIZ && this.q) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.s;
            HashMap map = new HashMap();
            map.put(Scene.SCENE_SERVICE, ProfileManager.VERSION);
            map.put("time", String.valueOf(jCurrentTimeMillis));
            map.put("type", String.valueOf(this.r));
            map.put("detail", this.f11036t);
            if (jCurrentTimeMillis > 5000) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            map.put("result", str);
            map.put("exit", ProfileManager.VERSION);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_use_behavior_recognition", map, "com.ss.android.ugc.aweme.live.feedpage.LiveUseBehaviorComponent", "com.ss.android.ugc.aweme.live.feedpage.LiveUseBehaviorComponent", "handleResumeP", "(Lcom/ss/android/ugc/aweme/feed/plato/core/FeedLifecycleParams;)V", "0");
            this.q = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) throws JSONException {
        IFeedViewHolder currentViewHolderP;
        BaseCommonLiveViewHolder baseCommonLiveViewHolder;
        boolean z;
        C917690Zsa c917690Zsa;
        C920120ZwV c920120ZwV;
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        if (this.f11035m && !C923670a2E.LIZIZ) {
            InterfaceC1659530tB6 interfaceC1659530tB6 = this.a;
            if (interfaceC1659530tB6 != null) {
                currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP();
            } else {
                currentViewHolderP = null;
            }
            if (currentViewHolderP instanceof BaseCommonLiveViewHolder) {
                baseCommonLiveViewHolder = (BaseCommonLiveViewHolder) currentViewHolderP;
            } else {
                baseCommonLiveViewHolder = null;
            }
            if (baseCommonLiveViewHolder != null && (c920120ZwV = baseCommonLiveViewHolder.j) != null) {
                z = c920120ZwV.l;
            } else {
                z = false;
            }
            this.q = z;
            this.s = System.currentTimeMillis();
            C923650a2C c923650a2C = this.l;
            if (c923650a2C != null) {
                int i = 2;
                c923650a2C.LIZ(2);
                if (this.q) {
                    float fAbs = Math.abs(c923650a2C.LJI);
                    float fAbs2 = Math.abs(c923650a2C.LJII);
                    int i2 = c923650a2C.LJFF;
                    float f = c923650a2C.LJIIIIZZ;
                    float f2 = c923650a2C.LJIIIZ;
                    long j = c923650a2C.LJIIL;
                    int i3 = C923660a2D.LIZJ;
                    float f3 = i3;
                    if (fAbs < f3 && fAbs2 < f3) {
                        i = 1;
                    } else if (i2 == -1 || 45 > i2 || (i2 >= 136 && (225 > i2 || i2 >= 316))) {
                        float f4 = (i3 * 24) / 16;
                        i = (fAbs >= f4 || fAbs2 >= f4) ? 4 : 3;
                    }
                    this.r = i;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("angle", i2);
                    jSONObject.put("xVelocity", Float.valueOf(f));
                    jSONObject.put("yVelocity", Float.valueOf(f2));
                    jSONObject.put("dragX", Float.valueOf(c923650a2C.LJI));
                    jSONObject.put("dragY", Float.valueOf(c923650a2C.LJII));
                    jSONObject.put("timestamp", j);
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject.put("roomId", this.o));
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    this.f11036t = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                    if (C084700Di.LIZ && (c917690Zsa = this.u) != null) {
                        long j2 = this.s;
                        String enterRoomType = getEventType();
                        String enterRoomBehavior = this.f11036t;
                        Intrinsics.checkNotNullParameter(enterRoomType, "enterRoomType");
                        Intrinsics.checkNotNullParameter(enterRoomBehavior, "enterRoomBehavior");
                        c917690Zsa.a = true;
                        c917690Zsa.b = j2;
                        c917690Zsa.c = enterRoomType;
                        c917690Zsa.d = enterRoomBehavior;
                    }
                }
            }
            this.l = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0244 A[LOOP:0: B:47:0x01f5->B:69:0x0244, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0259 A[EDGE_INSN: B:96:0x0259->B:71:0x0259 BREAK  A[LOOP:0: B:47:0x01f5->B:69:0x0244], SYNTHETIC] */
    @Override // X.InterfaceC21587719Ts
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onTouch(android.view.MotionEvent r19) {
        /*
            Method dump skipped, instructions count: 740
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.feedpage.LiveUseBehaviorComponent.onTouch(android.view.MotionEvent):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onAttach(Activity activity, Fragment fragment) {
        boolean z = C084700Di.LIZ;
        if (C084700Di.LIZ && this.u != null) {
            this.p = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(this.u);
        } else {
            this.p = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 599), 226));
        }
    }
}
