package com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition;

import X.AbstractC1367260lZh;
import X.AbstractC2330601G4p;
import X.C08NH;
import X.C0SUM;
import X.C0XNL;
import X.C1378400lrf;
import X.C1396800mLL;
import X.C19898212mX;
import X.C19898412mZ;
import X.C1G4D;
import X.C1G4K;
import X.C1G4O;
import X.C1G51;
import X.C1G52;
import X.C1G53;
import X.C2283391EJa;
import X.C2313251FZw;
import X.C2330581G4n;
import X.C427150GiE;
import X.InterfaceC1367050lZM;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS53S0100000_16;
import Y.AConsumerS127S0100000_40;
import Y.ATListenerS654S0100000_50;
import android.content.Context;
import android.graphics.Rect;
import android.os.SystemClock;
import android.text.Editable;
import android.text.Html;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchKeywordCount;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition.CameraPositionPageJumper;
import com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition.InfiniCameraPositionTagContainerView;
import com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition.rpc.DataRequestManager;
import com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition.rpc.DataSearchManager;
import com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition.rpc.model.Common;
import com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition.rpc.model.ShootPositionCommon;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS114S0110000_50;
import kotlin.jvm.internal.ALambdaS174S1100000_50;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes47.dex */
public final class InfiniCameraPositionTagContainerView extends FrameLayout implements JsEventSubscriber {
    public final C1G4O a;
    public final View b;
    public final EditText c;
    public final View d;
    public final View e;
    public final View f;
    public final RecyclerView g;
    public final View h;
    public final TextView i;
    public final View j;
    public final View k;
    public final View l;

    /* renamed from: m, reason: collision with root package name */
    public final C1396800mLL f13527m;
    public final C1396800mLL n;
    public final C2283391EJa o;
    public String p;
    public C19898212mX q;
    public SearchStatus r;
    public AbstractC2330601G4p s;

    /* renamed from: t, reason: collision with root package name */
    public final DataRequestManager f13528t;
    public final DataSearchManager u;
    public final CompositeDisposable v;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes36.dex */
    public static final class SearchStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SearchStatus[] $VALUES;
        public static final SearchStatus READ;
        public static final SearchStatus SEARCH;

        public static EnumEntries<SearchStatus> getEntries() {
            return $ENTRIES;
        }

        public static SearchStatus[] values() {
            return (SearchStatus[]) $VALUES.clone();
        }

        static {
            SearchStatus searchStatus = new SearchStatus("SEARCH", 0);
            SEARCH = searchStatus;
            SearchStatus searchStatus2 = new SearchStatus("READ", 1);
            READ = searchStatus2;
            SearchStatus[] searchStatusArr = {searchStatus, searchStatus2};
            $VALUES = searchStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(searchStatusArr);
        }

        public static SearchStatus valueOf(String str) {
            return (SearchStatus) Enum.valueOf(SearchStatus.class, str);
        }

        public SearchStatus(String str, int i) {
        }
    }

    public final void LIZJ() {
        if (this.r != SearchStatus.SEARCH) {
            return;
        }
        this.c.setText((CharSequence) null);
        this.c.clearFocus();
        this.a.LIZLLL();
    }

    public final void LJIIIIZZ() {
        SearchStatus searchStatus;
        Editable text = this.c.getText();
        if ((text != null && text.length() > 0) || this.c.hasFocus()) {
            searchStatus = SearchStatus.SEARCH;
        } else {
            searchStatus = SearchStatus.READ;
        }
        setSearchStatus(searchStatus);
    }

    public final void LJII() {
        int i = C19898412mZ.LIZ[this.r.ordinal()];
        if (i != 1) {
            if (i == 2) {
                C0SUM.LIZIZ(this.f);
                View view = this.d;
                if (view != null) {
                    view.setVisibility(0);
                    return;
                }
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        View view2 = this.f;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        C0SUM.LIZIZ(this.d);
    }

    public final void LJI() {
        int i;
        AbstractC2330601G4p abstractC2330601G4p = this.s;
        if (abstractC2330601G4p instanceof C1G52) {
            C0SUM.LIZIZ(this.g);
            C0SUM.LIZIZ(this.h);
            C0SUM.LIZIZ(this.j);
            if (this.s.LIZ) {
                View view = this.b;
                if (view != null) {
                    view.setVisibility(0);
                }
                View view2 = this.l;
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.topMargin = C427150GiE.LIZ(24.0d);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams);
                View view3 = this.l;
                if (view3 != null) {
                    view3.setVisibility(0);
                    return;
                }
                return;
            }
            C0SUM.LIZIZ(this.b);
            View view4 = this.l;
            ViewGroup.LayoutParams layoutParams2 = view4.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            marginLayoutParams2.topMargin = 0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, marginLayoutParams2);
            View view5 = this.l;
            if (view5 == null) {
                return;
            }
            view5.setVisibility(0);
            return;
        }
        if (abstractC2330601G4p instanceof C1G51) {
            C0SUM.LIZIZ(this.g);
            C0SUM.LIZIZ(this.h);
            C0SUM.LIZIZ(this.l);
            View view6 = this.b;
            if (view6 != null) {
                view6.setVisibility(0);
            }
            View view7 = this.j;
            if (view7 == null) {
                return;
            }
            view7.setVisibility(0);
            return;
        }
        if (abstractC2330601G4p instanceof C1G53) {
            C0SUM.LIZIZ(this.g);
            C0SUM.LIZIZ(this.l);
            C0SUM.LIZIZ(this.j);
            View view8 = this.b;
            if (view8 != null) {
                view8.setVisibility(0);
            }
            TextView textView = this.i;
            if (this.s.LIZ) {
                i = R.string.__res_0x7f110f77;
            } else {
                i = R.string.__res_0x7f110f76;
            }
            textView.setText(i);
            View view9 = this.h;
            if (view9 == null) {
                return;
            }
            view9.setVisibility(0);
            return;
        }
        if (abstractC2330601G4p instanceof C2330581G4n) {
            Intrinsics.checkNotNull(abstractC2330601G4p, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition.InfiniCameraPositionTagContainerView.DataDisplayStatus.HasData");
            C2330581G4n c2330581G4n = (C2330581G4n) abstractC2330601G4p;
            C0SUM.LIZIZ(this.h);
            C0SUM.LIZIZ(this.l);
            C0SUM.LIZIZ(this.j);
            View view10 = this.b;
            if (view10 != null) {
                view10.setVisibility(0);
            }
            RecyclerView recyclerView = this.g;
            if (recyclerView != null) {
                recyclerView.setVisibility(0);
            }
            if (this.s.LIZ) {
                if (!Intrinsics.areEqual(this.g.getAdapter(), this.n)) {
                    this.g.setAdapter(this.n);
                }
                if (c2330581G4n.LIZIZ) {
                    LLLLLIL(c2330581G4n.LIZLLL);
                } else {
                    setData(c2330581G4n.LIZLLL);
                }
            } else {
                if (!Intrinsics.areEqual(this.g.getAdapter(), this.f13527m)) {
                    this.g.setAdapter(this.f13527m);
                }
                setData(c2330581G4n.LIZLLL);
            }
            if (!c2330581G4n.LIZJ) {
                return;
            }
            this.g.scrollToPosition(0);
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final void setSearchStatus(SearchStatus searchStatus) {
        this.r = searchStatus;
        LJII();
    }

    public final void setDataDisplayStatus(AbstractC2330601G4p abstractC2330601G4p) {
        this.s = abstractC2330601G4p;
        LJI();
    }

    public final void LJFF(String str) {
        this.f13528t.LIZJ(this.a, new ALambdaS174S1100000_50(this, str, 26));
    }

    public final void LIZLLL(final boolean z) {
        this.f13528t.LJFF(this.a, new ALambdaS934S0100000_50(this, 259), new Function2<String, List<? extends ShootPositionCommon.ShootPosition>, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition.InfiniCameraPositionTagContainerView$doRecommend$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str, List<? extends ShootPositionCommon.ShootPosition> list) {
                AbstractC2330601G4p c2330581G4n;
                String packUuid = str;
                List<? extends ShootPositionCommon.ShootPosition> dataList = list;
                Intrinsics.checkNotNullParameter(packUuid, "packUuid");
                Intrinsics.checkNotNullParameter(dataList, "dataList");
                if (TextUtils.equals(this.this$0.a.LJ().getUuid(), packUuid)) {
                    InfiniCameraPositionTagContainerView infiniCameraPositionTagContainerView = this.this$0;
                    if (dataList.isEmpty()) {
                        c2330581G4n = new C1G53(false);
                    } else {
                        c2330581G4n = new C2330581G4n(false, false, z, dataList);
                    }
                    infiniCameraPositionTagContainerView.setDataDisplayStatus(c2330581G4n);
                    final InfiniCameraPositionTagContainerView infiniCameraPositionTagContainerView2 = this.this$0;
                    C19898212mX c19898212mX = infiniCameraPositionTagContainerView2.q;
                    if (c19898212mX != null && c19898212mX.LIZ != null) {
                        TimonTransmit.android_view_View_post(infiniCameraPositionTagContainerView2.g, new Runnable() { // from class: X.13vb
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                final Integer numValueOf;
                                String str2;
                                InfiniCameraPositionTagContainerView infiniCameraPositionTagContainerView3 = infiniCameraPositionTagContainerView2;
                                List<T> list2 = infiniCameraPositionTagContainerView3.f13527m.f3277m;
                                C19898212mX c19898212mX2 = null;
                                if (list2 != 0) {
                                    Iterator it = list2.iterator();
                                    int i = 0;
                                    while (true) {
                                        if (it.hasNext()) {
                                            ShootPositionCommon.ShootPosition shootPosition = (ShootPositionCommon.ShootPosition) it.next();
                                            C19898212mX c19898212mX3 = infiniCameraPositionTagContainerView3.q;
                                            if (c19898212mX3 != null) {
                                                str2 = c19898212mX3.LIZ;
                                            } else {
                                                str2 = null;
                                            }
                                            if (TextUtils.equals(str2, shootPosition.id)) {
                                                break;
                                            } else {
                                                i++;
                                            }
                                        } else {
                                            i = -1;
                                            break;
                                        }
                                    }
                                    numValueOf = Integer.valueOf(i);
                                } else {
                                    numValueOf = null;
                                }
                                InfiniCameraPositionTagContainerView infiniCameraPositionTagContainerView4 = infiniCameraPositionTagContainerView2;
                                C19898212mX c19898212mX4 = infiniCameraPositionTagContainerView4.q;
                                if (c19898212mX4 != null) {
                                    c19898212mX2 = new C19898212mX(c19898212mX4.LIZ, true);
                                }
                                infiniCameraPositionTagContainerView4.q = c19898212mX2;
                                if (numValueOf != null && numValueOf.intValue() >= 0) {
                                    infiniCameraPositionTagContainerView2.g.scrollToPosition(numValueOf.intValue());
                                    final InfiniCameraPositionTagContainerView infiniCameraPositionTagContainerView5 = infiniCameraPositionTagContainerView2;
                                    TimonTransmit.android_view_View_post(infiniCameraPositionTagContainerView5.g, new Runnable() { // from class: X.13va
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            RecyclerView.LayoutManager layoutManager = infiniCameraPositionTagContainerView5.g.getLayoutManager();
                                            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                                            ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(numValueOf.intValue(), 0);
                                        }
                                    });
                                }
                            }
                        });
                    }
                }
                return Unit.INSTANCE;
            }
        }, new ALambdaS934S0100000_50(this, 260));
    }

    public final C2313251FZw LIZIZ(ShootPositionCommon.ShootPosition shootPosition) {
        String str;
        String creationId = this.a.getCreationData().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(creationId, "toString(...)");
        }
        String str2 = shootPosition.id;
        if (str2 == null) {
            str2 = "";
        }
        C19898212mX c19898212mX = this.q;
        if (c19898212mX != null) {
            str = c19898212mX.LIZ;
        } else {
            str = null;
        }
        return new C2313251FZw(creationId, str2, str);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.tag.pag.cameraposition.InfiniCameraPositionTagContainerView", "com_ss_android_ugc_aweme_tools_infini_tag_page_cameraposition_InfiniCameraPositionTagContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(final Js2NativeEvent jsEvent) {
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        Disposable disposableSubscribe = Single.create(new SingleOnSubscribe() { // from class: X.0yxs
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<C1881980yxt> it) {
                Object objCreateFailure;
                Intrinsics.checkNotNullParameter(it, "it");
                Js2NativeEvent js2NativeEvent = jsEvent;
                Map<String, Object> map = null;
                try {
                    Gson gsonLIZIZ = C2325508x8.LIZIZ();
                    XReadableMap params = js2NativeEvent.getParams();
                    if (params != null) {
                        map = params.toMap();
                    }
                    objCreateFailure = (C1881980yxt) gsonLIZIZ.fromJson(C2325508x8.LIZJ(map), C1881980yxt.class);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.tag.pag.cameraposition.InfiniCameraPositionTagContainerView$onReceiveJsEvent$disposable$1", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure) && objCreateFailure != null) {
                    C1881880yxj.LIZIZ(it, objCreateFailure);
                } else {
                    C1881880yxj.LIZ(it, new Throwable("parse js result failed"));
                }
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS934S0100000_50(this, 262), 73), new AConsumerS127S0100000_40((Function1) AFLambdaS383S0000000_25.get$arr$(582), 73));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.v.add(disposableSubscribe);
    }

    public final void LIZ(C1G4O c1g4o, ShootPositionCommon.ShootPosition shootPosition) {
        String str;
        if (c1g4o.LJFF()) {
            CreationData creationData = this.a.getCreationData();
            Integer numValueOf = Integer.valueOf(this.a.LJJJJLI());
            String str2 = shootPosition.id;
            String strLIZLLL = this.f13528t.LIZLLL(this.a);
            if (strLIZLLL == null) {
                strLIZLLL = "";
            }
            String str3 = shootPosition.name;
            Common.UserStruct userStruct = shootPosition.authorInfo;
            if (userStruct != null) {
                str = userStruct.uid;
            } else {
                str = null;
            }
            C1G4K.LIZJ("shoot_position", "tag_rec", creationData, numValueOf, str2, strLIZLLL, str3, -1, str);
        }
        c1g4o.LJIIL(shootPosition);
    }

    public final void LJ(final String str, final boolean z) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.u.LIZ(this.a, str, z, new ALambdaS114S0110000_50(this, z, 4), new Function3<String, List<? extends ShootPositionCommon.ShootPosition>, Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition.InfiniCameraPositionTagContainerView$doSearch$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(String str2, List<? extends ShootPositionCommon.ShootPosition> list, Boolean bool) {
                AbstractC2330601G4p c2330581G4n;
                String packUuid = str2;
                List<? extends ShootPositionCommon.ShootPosition> dataList = list;
                boolean zBooleanValue = bool.booleanValue();
                Intrinsics.checkNotNullParameter(packUuid, "packUuid");
                Intrinsics.checkNotNullParameter(dataList, "dataList");
                if (TextUtils.equals(this.this$0.a.LJ().getUuid(), packUuid)) {
                    InfiniCameraPositionTagContainerView infiniCameraPositionTagContainerView = this.this$0;
                    if (dataList.isEmpty()) {
                        c2330581G4n = new C1G53(true);
                    } else {
                        boolean z2 = z;
                        c2330581G4n = new C2330581G4n(true, z2, !z2, dataList);
                    }
                    infiniCameraPositionTagContainerView.setDataDisplayStatus(c2330581G4n);
                    if (zBooleanValue) {
                        LLLLJI();
                    } else {
                        showLoadMoreLoading();
                    }
                    InfiniCameraPositionTagContainerView infiniCameraPositionTagContainerView2 = this.this$0;
                    infiniCameraPositionTagContainerView2.o.e = false;
                    CreationData creationData = infiniCameraPositionTagContainerView2.a.getCreationData();
                    int iLJJJJLI = this.this$0.a.LJJJJLI();
                    InfiniCameraPositionTagContainerView infiniCameraPositionTagContainerView3 = this.this$0;
                    String strLIZLLL = infiniCameraPositionTagContainerView3.f13528t.LIZLLL(infiniCameraPositionTagContainerView3.a);
                    if (strLIZLLL == null) {
                        strLIZLLL = "";
                    }
                    C1G4K.LJIIJJI("shoot_position", str, SystemClock.elapsedRealtime() - jElapsedRealtime, true, creationData, Integer.valueOf(iLJJJJLI), strLIZLLL);
                }
                return Unit.INSTANCE;
            }
        }, new Function2<String, List<? extends ShootPositionCommon.ShootPosition>, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition.InfiniCameraPositionTagContainerView$doSearch$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str2, List<? extends ShootPositionCommon.ShootPosition> list) {
                AbstractC2330601G4p c2330581G4n;
                String packUuid = str2;
                List<? extends ShootPositionCommon.ShootPosition> dataList = list;
                Intrinsics.checkNotNullParameter(packUuid, "packUuid");
                Intrinsics.checkNotNullParameter(dataList, "dataList");
                if (TextUtils.equals(this.this$0.a.LJ().getUuid(), packUuid)) {
                    InfiniCameraPositionTagContainerView infiniCameraPositionTagContainerView = this.this$0;
                    if (dataList.isEmpty()) {
                        c2330581G4n = new C1G51(true);
                    } else {
                        c2330581G4n = new C2330581G4n(true, false, false, dataList);
                    }
                    infiniCameraPositionTagContainerView.setDataDisplayStatus(c2330581G4n);
                    LLLLL();
                    InfiniCameraPositionTagContainerView infiniCameraPositionTagContainerView2 = this.this$0;
                    infiniCameraPositionTagContainerView2.o.e = false;
                    CreationData creationData = infiniCameraPositionTagContainerView2.a.getCreationData();
                    int iLJJJJLI = this.this$0.a.LJJJJLI();
                    InfiniCameraPositionTagContainerView infiniCameraPositionTagContainerView3 = this.this$0;
                    String strLIZLLL = infiniCameraPositionTagContainerView3.f13528t.LIZLLL(infiniCameraPositionTagContainerView3.a);
                    if (strLIZLLL == null) {
                        strLIZLLL = "";
                    }
                    C1G4K.LJIIJJI("shoot_position", str, SystemClock.elapsedRealtime() - jElapsedRealtime, false, creationData, Integer.valueOf(iLJJJJLI), strLIZLLL);
                }
                return Unit.INSTANCE;
            }
        }, new ALambdaS934S0100000_50(this, 261));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [X.0lZI, X.0mLL, androidx.recyclerview.widget.RecyclerView$Adapter] */
    /* JADX WARN: Type inference failed for: r6v2, types: [X.0lZI, X.0mLL] */
    public InfiniCameraPositionTagContainerView(final Context context, C1G4D containerProxy) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerProxy, "containerProxy");
        this.a = containerProxy;
        this.r = SearchStatus.READ;
        this.s = new C1G52(false);
        this.f13528t = new DataRequestManager();
        this.u = new DataSearchManager();
        this.v = new CompositeDisposable();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d35c7, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.content_container);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s0l);
        EditText editText = (EditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.1G4R
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                if (3 == i) {
                    this.a.a.LIZLLL();
                    return true;
                }
                return false;
            }
        });
        editText.addTextChangedListener(new C1378400lrf() { // from class: X.1G4q
            @Override // X.C1378400lrf, android.text.TextWatcher
            public final void afterTextChanged(Editable s) {
                Intrinsics.checkNotNullParameter(s, "s");
                this.a.LJIIIIZZ();
                this.a.LJ(s.toString(), false);
            }
        });
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.1G50
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.a.LJIIIIZZ();
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(editText, new ATListenerS654S0100000_50(this, 7));
        InputFilter[] filters = editText.getFilters();
        Intrinsics.checkNotNullExpressionValue(filters, "getFilters(...)");
        final int count = CameraPositionSearchKeywordCount.INSTANCE.getCount();
        editText.setFilters((InputFilter[]) ArraysKt___ArraysJvmKt.plus((InputFilter.LengthFilter[]) filters, new InputFilter.LengthFilter(count) { // from class: X.05Vf
            @Override // android.text.InputFilter.LengthFilter, android.text.InputFilter
            public final CharSequence filter(CharSequence source, int i, int i2, Spanned dest, int i3, int i4) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(dest, "dest");
                if (getMax() - (dest.length() - (i4 - i3)) < i2 - i) {
                    CreativeStyleToastFactory.LIZJ(context, "字数超过限制");
                }
                return super.filter(source, i, i2, dest, i3, i4);
            }
        }));
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "apply(...)");
        this.c = editText;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4o_res_0x7f0a051f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS40S0100000_2(this, 4304));
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "apply(...)");
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hnp);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new ACListenerS40S0100000_2(this, 4305));
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "apply(...)");
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.c2o);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, new ACListenerS40S0100000_2(this, 4306));
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "apply(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        final C08NH c08nh = new C08NH() { // from class: X.1G4X
            @Override // X.C08NH
            public final void LIZ(int i, ShootPositionCommon.ShootPosition data) {
                String str;
                Intrinsics.checkNotNullParameter(data, "data");
                CameraPositionPageJumper.LIZ(this.LIZ.getContext(), this.LIZ.LIZIZ(data));
                CreationData creationData = this.LIZ.a.getCreationData();
                int iLJJJJLI = this.LIZ.a.LJJJJLI();
                String str2 = data.id;
                String str3 = "";
                if (str2 == null) {
                    str2 = "";
                }
                InfiniCameraPositionTagContainerView infiniCameraPositionTagContainerView = this.LIZ;
                String strLIZLLL = infiniCameraPositionTagContainerView.f13528t.LIZLLL(infiniCameraPositionTagContainerView.a);
                if (strLIZLLL != null) {
                    str3 = strLIZLLL;
                }
                String str4 = data.name;
                Common.UserStruct userStruct = data.authorInfo;
                if (userStruct != null) {
                    str = userStruct.uid;
                } else {
                    str = null;
                }
                C1G4K.LJII("shoot_position", creationData, Integer.valueOf(iLJJJJLI), str2, str3, -1, str4, str, Integer.valueOf(i), "cover");
            }

            @Override // X.C08NH
            public final void LIZIZ(int i, ShootPositionCommon.ShootPosition data) {
                String str;
                Intrinsics.checkNotNullParameter(data, "data");
                CreationData creationData = this.LIZ.a.getCreationData();
                int iLJJJJLI = this.LIZ.a.LJJJJLI();
                String str2 = data.id;
                String str3 = "";
                if (str2 == null) {
                    str2 = "";
                }
                InfiniCameraPositionTagContainerView infiniCameraPositionTagContainerView = this.LIZ;
                String strLIZLLL = infiniCameraPositionTagContainerView.f13528t.LIZLLL(infiniCameraPositionTagContainerView.a);
                if (strLIZLLL != null) {
                    str3 = strLIZLLL;
                }
                String str4 = data.name;
                Common.UserStruct userStruct = data.authorInfo;
                if (userStruct != null) {
                    str = userStruct.uid;
                } else {
                    str = null;
                }
                C1G4K.LJIIIZ("shoot_position", creationData, Integer.valueOf(iLJJJJLI), str2, str3, -1, str4, Integer.valueOf(i), str);
            }

            @Override // X.C08NH
            public final void LIZJ(int i, ShootPositionCommon.ShootPosition data) {
                String str;
                Intrinsics.checkNotNullParameter(data, "data");
                InfiniCameraPositionTagContainerView infiniCameraPositionTagContainerView = this.LIZ;
                infiniCameraPositionTagContainerView.LIZ(infiniCameraPositionTagContainerView.a, data);
                CreationData creationData = this.LIZ.a.getCreationData();
                int iLJJJJLI = this.LIZ.a.LJJJJLI();
                String str2 = data.id;
                String str3 = "";
                if (str2 == null) {
                    str2 = "";
                }
                InfiniCameraPositionTagContainerView infiniCameraPositionTagContainerView2 = this.LIZ;
                String strLIZLLL = infiniCameraPositionTagContainerView2.f13528t.LIZLLL(infiniCameraPositionTagContainerView2.a);
                if (strLIZLLL != null) {
                    str3 = strLIZLLL;
                }
                String str4 = data.name;
                Common.UserStruct userStruct = data.authorInfo;
                if (userStruct != null) {
                    str = userStruct.uid;
                } else {
                    str = null;
                }
                C1G4K.LJII("shoot_position", creationData, Integer.valueOf(iLJJJJLI), str2, str3, -1, str4, str, Integer.valueOf(i), "select");
            }
        };
        ?? r2 = new AbstractC1367260lZh<ShootPositionCommon.ShootPosition>(c08nh) { // from class: X.0mLL
            public final C08NH o;

            {
                Intrinsics.checkNotNullParameter(c08nh, "onItemClickListener");
                this.o = c08nh;
            }

            @Override // X.AbstractC1367000lZH
            public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) {
                Intrinsics.checkNotNull(viewGroup);
                return new C1396790mLK(viewGroup);
            }

            /* JADX WARN: Removed duplicated region for block: B:92:0x018b  */
            @Override // X.AbstractC1367000lZH
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r14, int r15) {
                /*
                    Method dump skipped, instructions count: 398
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1396800mLL.onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
            }
        };
        Spanned spannedFromHtml = Html.fromHtml("<font color='#868383'>机位不合适？试试</font> <font color='#FE2C55'>创建机位</font>");
        TextView textView = r2.f;
        if (textView != null) {
            textView.setText(spannedFromHtml);
        }
        r2.e = spannedFromHtml;
        r2.LLLLIL(new ACListenerS40S0100000_2(this, 4307));
        r2.LLLLJI();
        this.f13527m = r2;
        final C08NH c08nh2 = new C08NH() { // from class: X.1G4W
            @Override // X.C08NH
            public final void LIZ(int i, ShootPositionCommon.ShootPosition data) {
                String string;
                String str;
                Intrinsics.checkNotNullParameter(data, "data");
                CameraPositionPageJumper.LIZ(this.LIZ.getContext(), this.LIZ.LIZIZ(data));
                CreationData creationData = this.LIZ.a.getCreationData();
                int iLJJJJLI = this.LIZ.a.LJJJJLI();
                Editable text = this.LIZ.c.getText();
                String str2 = "";
                if (text == null || (string = text.toString()) == null) {
                    string = "";
                }
                InfiniCameraPositionTagContainerView infiniCameraPositionTagContainerView = this.LIZ;
                String strLIZLLL = infiniCameraPositionTagContainerView.f13528t.LIZLLL(infiniCameraPositionTagContainerView.a);
                if (strLIZLLL != null) {
                    str2 = strLIZLLL;
                }
                String str3 = data.id;
                String str4 = data.name;
                Common.UserStruct userStruct = data.authorInfo;
                if (userStruct != null) {
                    str = userStruct.uid;
                } else {
                    str = null;
                }
                C1G4K.LJIIL("shoot_position", string, Integer.valueOf(iLJJJJLI), creationData, str3, Integer.valueOf(i), str2, str4, str, -1, "cover");
            }

            @Override // X.C08NH
            public final void LIZIZ(int i, ShootPositionCommon.ShootPosition data) {
                String string;
                String str;
                Intrinsics.checkNotNullParameter(data, "data");
                CreationData creationData = this.LIZ.a.getCreationData();
                int iLJJJJLI = this.LIZ.a.LJJJJLI();
                Editable text = this.LIZ.c.getText();
                String str2 = "";
                if (text == null || (string = text.toString()) == null) {
                    string = "";
                }
                InfiniCameraPositionTagContainerView infiniCameraPositionTagContainerView = this.LIZ;
                String strLIZLLL = infiniCameraPositionTagContainerView.f13528t.LIZLLL(infiniCameraPositionTagContainerView.a);
                if (strLIZLLL != null) {
                    str2 = strLIZLLL;
                }
                String str3 = data.id;
                String str4 = data.name;
                Common.UserStruct userStruct = data.authorInfo;
                if (userStruct != null) {
                    str = userStruct.uid;
                } else {
                    str = null;
                }
                C1G4K.LJIILJJIL("shoot_position", string, creationData, Integer.valueOf(iLJJJJLI), str3, Integer.valueOf(i), str2, str4, -1, str);
            }

            @Override // X.C08NH
            public final void LIZJ(int i, ShootPositionCommon.ShootPosition data) {
                String string;
                String str;
                Intrinsics.checkNotNullParameter(data, "data");
                this.LIZ.LIZLLL(false);
                InfiniCameraPositionTagContainerView infiniCameraPositionTagContainerView = this.LIZ;
                infiniCameraPositionTagContainerView.LIZ(infiniCameraPositionTagContainerView.a, data);
                CreationData creationData = this.LIZ.a.getCreationData();
                int iLJJJJLI = this.LIZ.a.LJJJJLI();
                Editable text = this.LIZ.c.getText();
                String str2 = "";
                if (text == null || (string = text.toString()) == null) {
                    string = "";
                }
                InfiniCameraPositionTagContainerView infiniCameraPositionTagContainerView2 = this.LIZ;
                String strLIZLLL = infiniCameraPositionTagContainerView2.f13528t.LIZLLL(infiniCameraPositionTagContainerView2.a);
                if (strLIZLLL != null) {
                    str2 = strLIZLLL;
                }
                String str3 = data.id;
                String str4 = data.name;
                Common.UserStruct userStruct = data.authorInfo;
                if (userStruct != null) {
                    str = userStruct.uid;
                } else {
                    str = null;
                }
                C1G4K.LJIIL("shoot_position", string, Integer.valueOf(iLJJJJLI), creationData, str3, Integer.valueOf(i), str2, str4, str, -1, "select");
            }
        };
        ?? r6 = new AbstractC1367260lZh<ShootPositionCommon.ShootPosition>(c08nh2) { // from class: X.0mLL
            public final C08NH o;

            {
                Intrinsics.checkNotNullParameter(c08nh2, "onItemClickListener");
                this.o = c08nh2;
            }

            @Override // X.AbstractC1367000lZH
            public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) {
                Intrinsics.checkNotNull(viewGroup);
                return new C1396790mLK(viewGroup);
            }

            @Override // X.AbstractC1367000lZH
            public final void onBindBasicViewHolder(RecyclerView.ViewHolder v, int v2) {
                /*
                    Method dump skipped, instructions count: 398
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1396800mLL.onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
            }
        };
        Spanned spannedFromHtml2 = Html.fromHtml("<font color='#868383'>机位不合适？试试</font> <font color='#FE2C55'>创建机位</font>");
        TextView textView2 = r6.f;
        if (textView2 != null) {
            textView2.setText(spannedFromHtml2);
        }
        r6.e = spannedFromHtml2;
        r6.LLLLIL(new ACListenerS40S0100000_2(this, 4308));
        r6.k = new InterfaceC1367050lZM() { // from class: X.1G4m
            @Override // X.InterfaceC1367050lZM
            public final void loadMore() {
                String string;
                InfiniCameraPositionTagContainerView infiniCameraPositionTagContainerView = this.a;
                Editable text = infiniCameraPositionTagContainerView.c.getText();
                if (text == null || (string = text.toString()) == null) {
                    string = "";
                }
                infiniCameraPositionTagContainerView.LJ(string, true);
            }
        };
        this.n = r6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fox);
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 1, false));
        recyclerView.setAdapter(r2);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0ME6
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                if (parent.getChildAdapterPosition(view) > 0 && (parent.getChildViewHolder(view) instanceof C1396790mLK)) {
                    outRect.top = C427150GiE.LIZ(16.0d);
                }
            }
        });
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        C2283391EJa c2283391EJa = new C2283391EJa((LinearLayoutManager) layoutManager, new ALambdaS575S0200000_50(recyclerView, this, 71));
        this.o = c2283391EJa;
        recyclerView.addOnScrollListener(c2283391EJa);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "apply(...)");
        this.g = recyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fd8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fd7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.i = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r3t);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v6s);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, new ACListenerS53S0100000_16(this, 129));
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "apply(...)");
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.loading);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        LJII();
        LJI();
        containerProxy.LJIILIIL().getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0zHe
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_CREATE) {
                    onCreate();
                } else if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
            public final void onCreate() {
                EventCenter.registerJsEventSubscriber("camera_position_info", this.a);
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                EventCenter.unregisterJsEventSubscriber("camera_position_info", this.a);
                this.a.f13528t.LIZ.dispose();
                DataSearchManager dataSearchManager = this.a.u;
                Disposable disposable = dataSearchManager.LIZIZ;
                if (disposable != null) {
                    disposable.dispose();
                }
                dataSearchManager.LIZIZ = null;
                this.a.v.dispose();
            }
        });
    }
}
