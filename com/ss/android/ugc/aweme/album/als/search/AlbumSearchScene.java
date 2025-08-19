package com.ss.android.ugc.aweme.album.als.search;

import X.C0QRW;
import X.C0QU6;
import X.C0QUB;
import X.C0QUF;
import X.C0QUG;
import X.C1868270ybm;
import X.C2234501CQz;
import X.C2268221DjV;
import X.C505060Jkb;
import X.C526220Kdd;
import X.C673270QMg;
import X.C675390QUk;
import X.C675420QUn;
import X.C675430QUo;
import X.InterfaceC672920QKx;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.ResultReceiver;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.forms.DuxLineInputView;
import com.bytedance.dux.searchbar.DuxSearchBar;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.als.search.holder.AlbumSearchTagItemDecoration;
import com.ss.android.ugc.aweme.album.als.search.holder.AlbumSearchTagLinearLayoutManager;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.model.MediaSelectPage;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.widget.FastScrollRecyclerView;
import com.ss.android.ugc.aweme.album.widget.TouchWatcherRelativeLayout;
import com.ss.android.ugc.aweme.shortvideo.model.AlbumSearchTagModel;
import com.ss.android.ugc.aweme.shortvideo.model.AlbumSearchTagModelKt;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS953S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes9.dex */
public final class AlbumSearchScene extends UIScene<C0QUF, C0QU6> {
    public boolean A;
    public final C0QRW a;
    public ViewGroup b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8557m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public ViewGroup s;

    /* renamed from: t, reason: collision with root package name */
    public ViewGroup.LayoutParams f8558t;
    public final C675390QUk u;
    public C673270QMg v;
    public final int w;
    public final boolean x;
    public final HashSet<MyMediaModel> y;
    public C675420QUn z;

    public final View LLJJIJIL() {
        Object value = this.r.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final FrameLayout LLJJJ() {
        Object value = this.q.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FrameLayout) value;
    }

    public final RecyclerView LLJJJIL() {
        Object value = this.f8557m.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (RecyclerView) value;
    }

    public final FastScrollRecyclerView LLJJL() {
        Object value = this.o.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FastScrollRecyclerView) value;
    }

    public final DuxSearchBar LLJLIL() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxSearchBar) value;
    }

    public final RecyclerView LLJLLIL() {
        Object value = this.k.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (RecyclerView) value;
    }

    public final TouchWatcherRelativeLayout LLJLLL() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TouchWatcherRelativeLayout) value;
    }

    public final ViewGroup LLJZIJLIL() {
        Object value = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewGroup) value;
    }

    public final FrameLayout LLL() {
        Object value = this.l.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FrameLayout) value;
    }

    public final FrameLayout LLLFF() {
        Object value = this.p.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FrameLayout) value;
    }

    public final ImageView LLLII() {
        Object value = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    public final FrameLayout LLLIIIIL() {
        Object value = this.n.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FrameLayout) value;
    }

    public final FrameLayout LLLIIL() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FrameLayout) value;
    }

    public final FrameLayout LLLIILIL() {
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FrameLayout) value;
    }

    public final SmartImageView LLLILZ() {
        Object value = this.i.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SmartImageView) value;
    }

    public final void LLLIZZ() {
        Iterator<MyMediaModel> it = this.y.iterator();
        while (it.hasNext()) {
            MyMediaModel next = it.next();
            next.getClass();
            next.r = ProfileManager.VERSION;
            next.s = null;
            next.u = null;
        }
        this.y.clear();
    }

    public final void LLLJIL() {
        View viewLJI;
        InterfaceC672920QKx interfaceC672920QKxInvoke = this.a.LIZLLL.invoke();
        if (interfaceC672920QKxInvoke != null && (viewLJI = interfaceC672920QKxInvoke.LJI()) != null) {
            ViewGroup viewGroup = this.s;
            if (viewGroup != null && Intrinsics.areEqual(viewGroup, viewLJI.getParent())) {
                return;
            }
            if (Intrinsics.areEqual(viewLJI.getParent(), LLJJJ())) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(LLJJJ(), viewLJI);
            }
            ViewGroup viewGroup2 = this.s;
            if (viewGroup2 != null) {
                ViewGroup.LayoutParams layoutParams = this.f8558t;
                if (layoutParams == null) {
                    layoutParams = viewLJI.getLayoutParams();
                }
                viewGroup2.addView(viewLJI, layoutParams);
            }
        }
    }

    public final void LLLLIILLL() {
        View viewLJI;
        InterfaceC672920QKx interfaceC672920QKxInvoke = this.a.LIZLLL.invoke();
        if (interfaceC672920QKxInvoke == null || (viewLJI = interfaceC672920QKxInvoke.LJI()) == null || Intrinsics.areEqual(viewLJI.getParent(), LLJJJ())) {
            return;
        }
        if (this.s == null && !Intrinsics.areEqual(viewLJI.getParent(), LLJJJ())) {
            ViewParent parent = viewLJI.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            this.s = (ViewGroup) parent;
            this.f8558t = viewLJI.getLayoutParams();
        }
        ViewParent parent2 = viewLJI.getParent();
        Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent2, viewLJI);
        FrameLayout frameLayoutLLJJJ = LLJJJ();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(viewLJI.getLayoutParams());
        layoutParams.gravity = 80;
        frameLayoutLLJJJ.addView(viewLJI, layoutParams);
    }

    public final void LLLLIILL() {
        AlbumSearchTagModel albumSearchTagModel;
        String tagText;
        String tagText2;
        AvAlbumModel avAlbumModelInvoke = this.a.LIZ.invoke();
        if (avAlbumModelInvoke != null) {
            albumSearchTagModel = avAlbumModelInvoke.g5;
        } else {
            albumSearchTagModel = null;
        }
        if (!AlbumSearchTagModelKt.LIZ(albumSearchTagModel)) {
            LLJLLIL().setVisibility(8);
            return;
        }
        String str = (String) getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.als.search.AlbumSearchScene$showSearchCategoryTagRecommendIfNeeded$currentSearchKey$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0QUF) obj).LJIIZILJ;
            }
        }).getValue();
        Map map = (Map) getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.als.search.AlbumSearchScene$showSearchCategoryTagRecommendIfNeeded$tagRecData$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0QUF) obj).LJIJJ;
            }
        }).getValue();
        int i = 0;
        if (str == null || StringsKt__StringsKt.isBlank(str) || map == null || map.isEmpty() || map.keySet().contains(str) || albumSearchTagModel == null || (tagText = albumSearchTagModel.getTagText()) == null || StringsKt__StringsKt.isBlank(tagText) || (albumSearchTagModel != null && (tagText2 = albumSearchTagModel.getTagText()) != null && tagText2.equals(str))) {
            String str2 = (String) getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.als.search.AlbumSearchScene$showSearchCategoryTagRecommendIfNeeded$selectedTag$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C0QUF) obj).LJIJ;
                }
            }).getValue();
            if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
                if (map != null && !map.isEmpty() && C505060Jkb.LIZ(map)) {
                    if (albumSearchTagModel != null && Intrinsics.areEqual(albumSearchTagModel.getResultPageHideTag(), Boolean.TRUE)) {
                        LLJLLIL().setVisibility(8);
                        LLLJL(albumSearchTagModel, str2);
                        return;
                    }
                    if (this.z == null) {
                        this.z = new C675420QUn(this.a.LIZ.invoke(), new C675430QUo(16, 202774563, ViewCompat.MEASURED_SIZE_MASK, -15329245, -2146035677), new ALambdaS900S0100000_16(this, 109), new ALambdaS900S0100000_16(this, 110), new ALambdaS953S0100000_16(this, 10));
                        RecyclerView recyclerViewLLJLLIL = LLJLLIL();
                        recyclerViewLLJLLIL.setAdapter(this.z);
                        Context context = recyclerViewLLJLLIL.getRootView().getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        recyclerViewLLJLLIL.setLayoutManager(new AlbumSearchTagLinearLayoutManager(context));
                        recyclerViewLLJLLIL.addItemDecoration(new AlbumSearchTagItemDecoration());
                    }
                    LLJLLIL().setVisibility(0);
                    C675420QUn c675420QUn = this.z;
                    if (c675420QUn != null) {
                        List data = CollectionsKt___CollectionsKt.toList(map.keySet());
                        Intrinsics.checkNotNullParameter(data, "data");
                        ((ArrayList) c675420QUn.f).clear();
                        ((ArrayList) c675420QUn.f).addAll(data);
                        c675420QUn.notifyDataSetChanged();
                    }
                    RecyclerView recyclerViewLLJLLIL2 = LLJLLIL();
                    Set setKeySet = map.keySet();
                    String str3 = (String) getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.als.search.AlbumSearchScene$showSearchCategoryTagRecommendIfNeeded$5
                        @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                        public Object get(Object obj) {
                            return ((C0QUF) obj).LJIJ;
                        }
                    }).getValue();
                    if (str3 != null && !StringsKt__StringsKt.isBlank(str3) && !setKeySet.isEmpty()) {
                        Iterator it = setKeySet.iterator();
                        int i2 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            if (i2 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            if (Intrinsics.areEqual(next, str3)) {
                                if (i2 >= 0) {
                                    i = i2;
                                }
                            } else {
                                i2++;
                            }
                        }
                    }
                    recyclerViewLLJLLIL2.smoothScrollToPosition(i);
                    LLJLLIL().requestLayout();
                    LLLJL(albumSearchTagModel, str2);
                    return;
                }
                LLJLLIL().setVisibility(8);
                LLLJL(albumSearchTagModel, str2);
                return;
            }
            LLJLLIL().setVisibility(8);
            LLLJL(albumSearchTagModel, null);
            return;
        }
        LLJLLIL().setVisibility(8);
    }

    public final void LLLL(View view) {
        Object systemService = view.getContext().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        final Handler handler = view.getHandler();
        ((InputMethodManager) systemService).showSoftInput(view, 2, new ResultReceiver(handler) { // from class: com.ss.android.ugc.aweme.album.als.search.AlbumSearchScene$showKeyboard$1
            @Override // android.os.ResultReceiver
            public final void onReceiveResult(int i, Bundle bundle) {
                super.onReceiveResult(i, bundle);
                C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[onReceiveShowKeyboardResult] code:");
                sb.append(i);
                StringBuilderCache.release(sb);
                c1868270ybm.LIZLLL("AlbumSearch");
            }
        });
        Editable text = LLJLIL().getDuxInputView().getEditText().getText();
        if (text != null && text.length() != 0) {
            LLJLIL().getDuxInputView().showClear();
        }
    }

    public AlbumSearchScene(C0QRW uiDependency) {
        Intrinsics.checkNotNullParameter(uiDependency, "uiDependency");
        this.a = uiDependency;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 154));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 148));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 146));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 155));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 152));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 149));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 156));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 157));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 150));
        this.f8557m = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 143));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 153));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 144));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 151));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 141));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 140));
        SearchPageStatus searchPageStatus = SearchPageStatus.EMPTY_STATUS_PAGE;
        this.u = new C675390QUk(uiDependency, new ALambdaS847S0100000_16(this, 142));
        this.w = R.layout.__res_0x7f0d1ee6;
        this.x = C2268221DjV.LIZ().LJJLIIIJLJLI().isFontScaleMode();
        this.y = new HashSet<>();
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.als.search.AlbumSearchScene.onActivityCreated.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0QUF) obj).LIZ;
            }
        }), new ALambdaS900S0100000_16(this, 103));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.als.search.AlbumSearchScene.onActivityCreated.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0QUF) obj).LJI;
            }
        }), new ALambdaS900S0100000_16(this, 106));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.als.search.AlbumSearchScene.onActivityCreated.5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0QUF) obj).LJIJI;
            }
        }), new ALambdaS900S0100000_16(this, 107));
        getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.als.search.AlbumSearchScene.onActivityCreated.7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0QUF) obj).LJIJJLI;
            }
        });
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.als.search.AlbumSearchScene.onActivityCreated.8
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0QUF) obj).LIZJ;
            }
        }), new ALambdaS900S0100000_16(this, 108));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.als.search.AlbumSearchScene.onActivityCreated.10
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0QUF) obj).LIZLLL;
            }
        }), new ALambdaS900S0100000_16(this, 93));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.als.search.AlbumSearchScene.onActivityCreated.12
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0QUF) obj).LJFF;
            }
        }), new ALambdaS900S0100000_16(this, 94));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.als.search.AlbumSearchScene.onActivityCreated.14
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0QUF) obj).LJII;
            }
        }), new ALambdaS900S0100000_16(this, 95));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.als.search.AlbumSearchScene.onActivityCreated.16
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0QUF) obj).LJIIIIZZ;
            }
        }), new ALambdaS900S0100000_16(this, 96));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.als.search.AlbumSearchScene.onActivityCreated.18
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C0QUF) obj).LJIIIZ);
            }
        }), new ALambdaS900S0100000_16(this, 97));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.als.search.AlbumSearchScene.onActivityCreated.20
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0QUF) obj).LJIIJ;
            }
        }), new ALambdaS900S0100000_16(this, 98));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.als.search.AlbumSearchScene.onActivityCreated.22
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0QUF) obj).LJIIJJI;
            }
        }), new ALambdaS900S0100000_16(this, 99));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.als.search.AlbumSearchScene.onActivityCreated.24
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0QUF) obj).LJIIL;
            }
        }), new ALambdaS900S0100000_16(this, 100));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.als.search.AlbumSearchScene.onActivityCreated.26
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0QUF) obj).LJIILIIL;
            }
        }), new ALambdaS900S0100000_16(this, 101));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.als.search.AlbumSearchScene.onActivityCreated.28
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0QUF) obj).LJIILJJIL;
            }
        }), new ALambdaS900S0100000_16(this, 102));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.als.search.AlbumSearchScene.onActivityCreated.30
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0QUF) obj).LJIILL;
            }
        }), new ALambdaS900S0100000_16(this, 104));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.als.search.AlbumSearchScene.onActivityCreated.32
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0QUF) obj).LIZIZ;
            }
        }), new ALambdaS900S0100000_16(this, 105));
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x01e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJJIJIIJIL(java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 985
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.als.search.AlbumSearchScene.LLJJIJIIJIL(java.lang.String):void");
    }

    public static void LLLILZJ(AppCompatEditText appCompatEditText, IBinder iBinder) {
        Object systemService = appCompatEditText.getContext().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        final Handler handler = appCompatEditText.getHandler();
        ((InputMethodManager) systemService).hideSoftInputFromWindow(iBinder, 0, new ResultReceiver(handler) { // from class: com.ss.android.ugc.aweme.album.als.search.AlbumSearchScene$hideKeyboard$1
            @Override // android.os.ResultReceiver
            public final void onReceiveResult(int i, Bundle bundle) {
                super.onReceiveResult(i, bundle);
                C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[onReceiveHideKeyboardResult] code:");
                sb.append(i);
                StringBuilderCache.release(sb);
                c1868270ybm.LIZLLL("AlbumSearch");
            }
        });
    }

    public final void LLLILZLLLI(MyMediaModel myMediaModel, boolean z) {
        String str;
        if (myMediaModel == null) {
            return;
        }
        int i = C0QUB.LIZ[((SearchPageStatus) getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.als.search.AlbumSearchScene$onSelectMediaModel$curStatus$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0QUF) obj).LIZIZ;
            }
        }).getValue()).ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4 && i != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    myMediaModel.s = (String) getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.als.search.AlbumSearchScene$onSelectMediaModel$2
                        @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                        public Object get(Object obj) {
                            return ((C0QUF) obj).LJIIZILJ;
                        }
                    }).getValue();
                    myMediaModel.r = "2";
                }
            } else {
                myMediaModel.r = "3";
                C0QUG c0qug = (C0QUG) getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.als.search.AlbumSearchScene$onSelectMediaModel$1
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((C0QUF) obj).LJIILLIIL;
                    }
                }).getValue();
                if (c0qug != null) {
                    str = c0qug.LIZ;
                } else {
                    str = null;
                }
                myMediaModel.u = str;
            }
        }
        Map map = (Map) getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.album.als.search.AlbumSearchScene$onSelectMediaModel$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0QUF) obj).LJIJJ;
            }
        }).getValue();
        if (map != null) {
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                if (((C526220Kdd) ((Map.Entry) it.next()).getValue()).LIZJ.contains(myMediaModel)) {
                    myMediaModel.f8574t = Boolean.TRUE;
                }
            }
        }
        this.y.add(myMediaModel);
        if (z) {
            myMediaModel.p = MediaSelectPage.ALBUM_SEARCH_PAGE;
        } else {
            myMediaModel.p = null;
        }
    }

    public final void LLLJL(AlbumSearchTagModel albumSearchTagModel, String str) {
        String tagText;
        Editable text;
        String string;
        if (AlbumSearchTagModelKt.LIZ(albumSearchTagModel)) {
            String tagText2 = null;
            if (albumSearchTagModel != null && (tagText = albumSearchTagModel.getTagText()) != null && !StringsKt__StringsKt.isBlank(tagText)) {
                if (((str == null || StringsKt__StringsKt.isBlank(str)) && ((text = LLJLIL().getDuxInputView().getEditText().getText()) == null || (string = text.toString()) == null || StringsKt__StringsKt.isBlank(string))) || Intrinsics.areEqual(str, "全部")) {
                    DuxLineInputView duxInputView = LLJLIL().getDuxInputView();
                    if (albumSearchTagModel != null) {
                        tagText2 = albumSearchTagModel.getTagText();
                    }
                    duxInputView.setText(tagText2);
                    LLJLIL().getDuxInputView().getEditText().setSelection(LLJLIL().getDuxInputView().getEditText().length());
                } else if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                    LLJLIL().getDuxInputView().setText(str);
                    LLJLIL().getDuxInputView().getEditText().setSelection(LLJLIL().getDuxInputView().getEditText().length());
                }
                AppCompatEditText editText = LLJLIL().getDuxInputView().getEditText();
                IBinder windowToken = LLJLIL().getDuxInputView().getEditText().getWindowToken();
                Intrinsics.checkNotNullExpressionValue(windowToken, "getWindowToken(...)");
                LLLILZJ(editText, windowToken);
                LLJLIL().getDuxInputView().getEditText().clearFocus();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x03e7  */
    /* JADX WARN: Type inference failed for: r6v1, types: [X.0QMg, com.ss.android.ugc.aweme.album.ui.fragment.MvImageChooseAdapter] */
    @Override // com.bytedance.scene.Scene
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r15, android.os.Bundle r16) {
        /*
            Method dump skipped, instructions count: 1034
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.als.search.AlbumSearchScene.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        ViewGroup viewGroup;
        View viewLIZIZ;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        try {
            viewLIZIZ = C2234501CQz.LIZIZ(container.getContext(), this.w, container, false, -1);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.als.sea.alb13", "ocv", "java/lang/Exception", ProfileManager.VERSION);
            C1868270ybm.LIZJ.LJII(e);
        }
        if (viewLIZIZ instanceof ViewGroup) {
            viewGroup = (ViewGroup) viewLIZIZ;
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, this.w, container, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
            viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        this.b = viewGroup;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            return null;
        }
        return viewGroup;
    }
}
