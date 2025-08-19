package com.minigame.merge.miniapp.view;

import X.C06UI;
import X.C06UJ;
import X.C0BLQ;
import X.C0XNL;
import X.C1C60;
import X.C1C62;
import X.C1C7N;
import X.C1C7O;
import X.C492110JBm;
import X.C492120JBn;
import Y.ACListenerS41S0100000_3;
import android.content.Context;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.bytedance.minigame.merge.cpapi.impl.handler.entity.GamePanelModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.ttm.player.MediaPlayer;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS67S0500000_47;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes43.dex */
public abstract class RecommendGameView extends FrameLayout implements C1C60 {
    public static C1C7N g = new C1C7N(108.0f, 312.0f, 13.0f, 48.0f, 50.0f, 9.5f, 4.0f);
    public static BdpAppContext h;
    public List<C492110JBm> a;
    public C06UI b;
    public C06UJ c;
    public final Lazy d;
    public final Lazy e;
    public Map<Integer, View> f;

    public abstract void LIZJ(List<C492110JBm> list);

    public abstract void LJ();

    public abstract RecyclerView.ItemDecoration getCurrentItemDecoration();

    public abstract RecyclerView.LayoutManager getLayoutManager();

    public abstract /* synthetic */ String getRecommendType();

    @Override // X.C1C64
    public List<C492110JBm> getDataList() {
        return this.a;
    }

    @Override // X.C1C60
    public final void hide() {
        setVisibility(8);
    }

    private final RecyclerView.ItemDecoration getItemDecoration() {
        return (RecyclerView.ItemDecoration) this.e.getValue();
    }

    private final C1C7O getMAdapter() {
        return (C1C7O) this.d.getValue();
    }

    @Override // X.C1C64
    public final boolean hasData() {
        if (this.a.size() > 0) {
            return true;
        }
        return false;
    }

    @Override // X.C1C64
    public final boolean isShowing() {
        if (getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override // X.C1C64
    public final boolean isLandScape() {
        IAppInfo appInfo;
        BdpAppContext bdpAppContext = h;
        if (bdpAppContext != null && (appInfo = bdpAppContext.getAppInfo()) != null) {
            return appInfo.isLandScape();
        }
        return false;
    }

    @Override // X.C1C60
    public final void onDestroy() {
        ViewGroup viewGroup;
        hide();
        this.a.clear();
        ViewParent parent = getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        RecyclerView recyclerView = (RecyclerView) LIZIZ(R.id.qvh);
        if (recyclerView != null) {
            recyclerView.setAdapter(getMAdapter());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZIZ(R.id.qwk), new ACListenerS41S0100000_3(this, 274));
        RecyclerView recyclerView2 = (RecyclerView) LIZIZ(R.id.qvh);
        if (recyclerView2 != null) {
            recyclerView2.removeItemDecoration(getItemDecoration());
        }
        RecyclerView recyclerView3 = (RecyclerView) LIZIZ(R.id.qvh);
        if (recyclerView3 != null) {
            recyclerView3.addItemDecoration(getItemDecoration());
        }
        RecyclerView recyclerView4 = (RecyclerView) LIZIZ(R.id.qvh);
        if (recyclerView4 != null) {
            recyclerView4.setLayoutManager(getLayoutManager());
        }
        if (this instanceof C0BLQ) {
            setBackgroundColor(ResUtils.getColor(R.color.__res_0x7f0604cf));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, null);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, null);
            setClickable(false);
        }
    }

    @Override // X.C1C60
    public void setCurrentAppContext(BdpAppContext bdpAppContext) {
        h = bdpAppContext;
    }

    @Override // X.C1C60
    public void setData(List<C492110JBm> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.a = list;
    }

    public View LIZIZ(int i) {
        if (this.f == null) {
            this.f = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.f.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.f.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.mi.me.m.v.RecommendGameView", "com_minigame_merge_miniapp_view_RecommendGameView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void LIZ(C492120JBn clickListener, C1C62 closeListener, GamePanelModel gamePanelModel) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        Intrinsics.checkNotNullParameter(closeListener, "closeListener");
        LIZLLL(this.a, clickListener, closeListener, gamePanelModel);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendGameView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d24a1, this);
        this.a = new ArrayList();
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 148));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        this.f = new LinkedHashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL(List<C492110JBm> list, C06UJ c06uj, C06UI c06ui, GamePanelModel gamePanelModel) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = list;
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            BdpPool.runOnMain(new ALambdaS67S0500000_47(this, (RecommendGameView) objectRef, (Ref.ObjectRef<List<C492110JBm>>) c06uj, (C06UJ) c06ui, (C06UI) gamePanelModel, (GamePanelModel) 1));
            return;
        }
        LIZJ((List) objectRef.element);
        ((List) objectRef.element).size();
        LJ();
        this.b = c06ui;
        this.c = c06uj;
        this.a = (List) objectRef.element;
        C1C7O mAdapter = getMAdapter();
        List list2 = (List) objectRef.element;
        mAdapter.getClass();
        Intrinsics.checkNotNullParameter(list2, "list");
        mAdapter.a.clear();
        mAdapter.a.addAll(list2);
        mAdapter.notifyDataSetChanged();
        setVisibility(0);
    }
}
