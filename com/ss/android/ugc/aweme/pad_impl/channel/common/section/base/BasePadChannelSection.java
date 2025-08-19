package com.ss.android.ugc.aweme.pad_impl.channel.common.section.base;

import X.C09BW;
import X.C0QLV;
import X.C0XNL;
import X.C109C;
import X.C10AH;
import X.C10AW;
import X.C10CJ;
import X.C1214150hak;
import X.C19244310Ak;
import X.C19244510Am;
import X.C19244710Ao;
import X.C19244810Ap;
import X.C19244910Aq;
import X.C19245410Av;
import X.InterfaceC19245210At;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.PadChannelSectionType;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes33.dex */
public abstract class BasePadChannelSection extends FrameLayout {
    public static final Set<String> A = SetsKt__SetsKt.setOf((Object[]) new String[]{"history_list_v2", "child_history"});
    public final PadChannelSectionType a;
    public boolean b;
    public CoroutineScope c;
    public View d;
    public C10CJ e;
    public C10CJ f;
    public String g;
    public C19244510Am h;
    public SectionInteractType i;
    public PadChannelSectionType j;
    public String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public int f11496m;
    public int n;
    public ArrayList<C19244810Ap> o;
    public C19245410Av p;
    public Function1<? super String, Unit> q;
    public Function1<? super String, Unit> r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f11497t;
    public C10AW u;
    public boolean v;
    public boolean w;
    public int x;
    public C10AH y;
    public C109C z;

    public abstract void LIZJ();

    public String LJ() {
        return null;
    }

    public void LJII(boolean z) {
    }

    public boolean getNeedFocus() {
        return false;
    }

    public int getResId() {
        return 0;
    }

    public abstract void setTopPadding(int i);

    public final C109C getColorConfig() {
        return this.z;
    }

    public final int getColorMode() {
        return this.x;
    }

    public final View getContainerView() {
        return this.d;
    }

    public final boolean getEnableLight() {
        return this.v;
    }

    public final int getIndex() {
        return this.s;
    }

    public final Function1<String, Unit> getMCardClickListener() {
        return this.q;
    }

    public final ArrayList<C19244810Ap> getMCardList() {
        return this.o;
    }

    public final C19245410Av getMCardSizeFormula() {
        return this.p;
    }

    public final View getMContainerView() {
        return this.d;
    }

    public final C10CJ getMFromPage() {
        return this.f;
    }

    public final C19244510Am getMHeaderInfo() {
        return this.h;
    }

    public final int getMIndex() {
        return this.s;
    }

    public final SectionInteractType getMInteractType() {
        return this.i;
    }

    public final int getMLandscapeSpanCount() {
        return this.n;
    }

    public final C10CJ getMPageKey() {
        return this.e;
    }

    public final String getMPageTitle() {
        return this.g;
    }

    public final int getMPortraitSpanCount() {
        return this.f11496m;
    }

    public final Function1<String, Unit> getMRefreshSectionListener() {
        return this.r;
    }

    public final int getMSectionCardOffset() {
        return this.f11497t;
    }

    public final C10AH getMSectionGridConfig() {
        return this.y;
    }

    public final String getMSectionId() {
        return this.l;
    }

    public final String getMSectionName() {
        return this.k;
    }

    public final PadChannelSectionType getMSectionType() {
        return this.j;
    }

    public final C10AW getNewHeaderInfo() {
        return this.u;
    }

    public final String getSectionName() {
        return this.k;
    }

    public PadChannelSectionType getSectionType() {
        return this.a;
    }

    public final CoroutineScope getMCoroutineScope() {
        if (this.c == null) {
            this.c = CoroutineScopeKt.MainScope();
        }
        return this.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        CoroutineScope mCoroutineScope;
        super.onDetachedFromWindow();
        if (!this.b && (mCoroutineScope = getMCoroutineScope()) != null) {
            CoroutineScopeKt.cancel$default(mCoroutineScope, null, 1, null);
        }
    }

    public void LJIIJJI() {
        InterfaceC19245210At interfaceC19245210AtLIZ;
        String icon;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        C19244510Am c19244510Am = this.h;
        if (c19244510Am != null && (interfaceC19245210AtLIZ = c19244510Am.LIZ()) != null && (icon = interfaceC19245210AtLIZ.getIcon()) != null && icon.length() > 0) {
            SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.suo);
            smartImageView.setVisibility(0);
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(icon);
            lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.RGB_565);
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.display();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sut);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams.setMargins(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), C1214150hak.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById), C1214150hak.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById), C1214150hak.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById));
                }
            }
        }
    }

    public final void setColorMode(int i) {
        this.x = i;
    }

    public final void setEnableLight(boolean z) {
        this.v = z;
    }

    public final void setMCardClickListener(Function1<? super String, Unit> function1) {
        this.q = function1;
    }

    public final void setMCardList(ArrayList<C19244810Ap> arrayList) {
        this.o = arrayList;
    }

    public final void setMCardSizeFormula(C19245410Av c19245410Av) {
        this.p = c19245410Av;
    }

    public final void setMContainerView(View view) {
        this.d = view;
    }

    public final void setMCoroutineScope(CoroutineScope coroutineScope) {
        this.c = coroutineScope;
    }

    public final void setMHeaderInfo(C19244510Am c19244510Am) {
        this.h = c19244510Am;
    }

    public final void setMIndex(int i) {
        this.s = i;
    }

    public final void setMLandscapeSpanCount(int i) {
        this.n = i;
    }

    public final void setMPageTitle(String str) {
        this.g = str;
    }

    public final void setMPortraitSpanCount(int i) {
        this.f11496m = i;
    }

    public final void setMRefreshSectionListener(Function1<? super String, Unit> function1) {
        this.r = function1;
    }

    public final void setMSectionCardOffset(int i) {
        this.f11497t = i;
    }

    public final void setMSectionGridConfig(C10AH c10ah) {
        this.y = c10ah;
    }

    public final void setMSectionId(String str) {
        this.l = str;
    }

    public final void setNewHeaderInfo(C10AW c10aw) {
        this.u = c10aw;
    }

    public final void setSectionCardOffset(int i) {
        this.f11497t = i;
    }

    public final void setSkyLight(boolean z) {
        this.w = z;
    }

    public final void setColorConfig(C109C c109c) {
        Intrinsics.checkNotNullParameter(c109c, "<set-?>");
        this.z = c109c;
    }

    public final void setFromPage(C10CJ fromPage) {
        Intrinsics.checkNotNullParameter(fromPage, "fromPage");
        this.f = fromPage;
    }

    public final void setMFromPage(C10CJ c10cj) {
        Intrinsics.checkNotNullParameter(c10cj, "<set-?>");
        this.f = c10cj;
    }

    public final void setMInteractType(SectionInteractType sectionInteractType) {
        Intrinsics.checkNotNullParameter(sectionInteractType, "<set-?>");
        this.i = sectionInteractType;
    }

    public final void setMPageKey(C10CJ c10cj) {
        Intrinsics.checkNotNullParameter(c10cj, "<set-?>");
        this.e = c10cj;
    }

    public final void setMSectionName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.k = str;
    }

    public final void setMSectionType(PadChannelSectionType padChannelSectionType) {
        Intrinsics.checkNotNullParameter(padChannelSectionType, "<set-?>");
        this.j = padChannelSectionType;
    }

    public final void setRefreshSectionListener(Function1<? super String, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.r = listener;
    }

    public Object LIZLLL(Continuation<? super Unit> continuation) {
        LJIIJJI();
        LIZJ();
        return Unit.INSTANCE;
    }

    public void LJIIIIZZ(BreakPointClass windowSizeClass) {
        Intrinsics.checkNotNullParameter(windowSizeClass, "windowSizeClass");
        LIZJ();
    }

    public final void setCoroutineScope(CoroutineScope coroutineScope) {
        if (coroutineScope != null) {
            this.b = true;
        } else {
            coroutineScope = CoroutineScopeKt.MainScope();
        }
        this.c = coroutineScope;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.com.sec4.ba.BasePadChannelSection", "com_ss_android_ugc_aweme_pad_impl_channel_common_section_base_BasePadChannelSection_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static void LJIIJ(RecyclerView recyclerView) {
        RecyclerView.LayoutManager layoutManager;
        if (recyclerView != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
            if (layoutManager instanceof LinearLayoutManager) {
                if (recyclerView.getScrollState() == 0) {
                    RecyclerView.Adapter adapter = recyclerView.getAdapter();
                    if (adapter != null) {
                        adapter.notifyDataSetChanged();
                        return;
                    }
                    return;
                }
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                int iMin = Math.min(linearLayoutManager.findLastVisibleItemPosition() + 3, linearLayoutManager.getItemCount());
                RecyclerView.Adapter adapter2 = recyclerView.getAdapter();
                if (adapter2 == null) {
                    return;
                }
                adapter2.notifyItemRangeChanged(iFindFirstVisibleItemPosition, iMin - iFindFirstVisibleItemPosition);
                return;
            }
            RecyclerView.Adapter adapter3 = recyclerView.getAdapter();
            if (adapter3 == null) {
                return;
            }
            adapter3.notifyDataSetChanged();
        }
    }

    public final void setUpCardGridInfo(C19244910Aq section) {
        C19244710Ao c19244710Ao;
        Intrinsics.checkNotNullParameter(section, "section");
        ArrayList<C19244810Ap> arrayListLIZJ = section.LIZJ();
        if (arrayListLIZJ != null) {
            Iterator<C19244810Ap> it = arrayListLIZJ.iterator();
            while (it.hasNext()) {
                C19244810Ap next = it.next();
                next.LJIILIIL(Integer.valueOf(section.LJFF()));
                HashMap<String, C19244710Ao> mapLIZIZ = section.LIZIZ();
                if (mapLIZIZ != null && (c19244710Ao = mapLIZIZ.get(String.valueOf(next.LJII()))) != null) {
                    next.LJIIJ(c19244710Ao.LIZIZ());
                    next.LJIIL(c19244710Ao.LIZ());
                    next.LJIIJJI(c19244710Ao.LIZJ());
                }
            }
        }
    }

    public void LJIIIZ(int i, ArrayList arrayList) {
        this.f11497t = i;
    }

    public final void LJFF(ArrayList<C19244810Ap> arrayList, PadChannelSectionType sectionType) {
        Intrinsics.checkNotNullParameter(sectionType, "sectionType");
        this.o = arrayList;
        this.j = sectionType;
        CoroutineScope mCoroutineScope = getMCoroutineScope();
        if (mCoroutineScope == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(mCoroutineScope, Dispatchers.getMain(), null, new BasePadChannelSection$fillSection$1(this, null), 2, null);
    }

    public static View LJI(Context context, int i) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(context, "context");
        ComponentCallbacks2 componentCallbacks2LIZ = ContextExtKt.LIZ(context);
        if (componentCallbacks2LIZ != null) {
            if (componentCallbacks2LIZ instanceof C0QLV) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = ((C0QLV) componentCallbacks2LIZ).getInflater().LIZ(i);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, new FrameLayout(context), false);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, new FrameLayout(context), false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasePadChannelSection(Context context, AttributeSet attributeSet, PadChannelSectionType sectionType) throws Throwable {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sectionType, "sectionType");
        this.a = sectionType;
        C10CJ c10cj = C10CJ.LJIILJJIL;
        this.e = c10cj;
        this.f = c10cj;
        this.i = SectionInteractType.PAD_CHANNEL_HEAD_STABLE_NUM;
        this.j = PadChannelSectionType.NORMAL;
        this.k = "";
        this.l = "";
        this.f11496m = 4;
        this.n = 5;
        this.s = -1;
        View viewLJI = LJI(context, getResId());
        this.d = viewLJI;
        addView(viewLJI);
        this.z = C19244310Ak.LIZIZ;
    }

    public void LJIIL(C19244910Aq section, C10CJ pageKey, String str) {
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        this.e = pageKey;
        this.g = str;
        this.l = section.LJIIIZ();
        this.y = section.LJII();
        boolean zLIZ = C09BW.LIZ(Integer.valueOf(section.LJFF()));
        this.v = zLIZ;
        this.z = C19244310Ak.LIZ(this.x, zLIZ);
        CoroutineScope mCoroutineScope = getMCoroutineScope();
        if (mCoroutineScope == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(mCoroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new BasePadChannelSection$setUpSection$2(this, section, null), 2, null);
    }
}
