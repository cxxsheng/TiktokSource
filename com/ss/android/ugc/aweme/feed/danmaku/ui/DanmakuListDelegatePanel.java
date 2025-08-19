package com.ss.android.ugc.aweme.feed.danmaku.ui;

import X.C0WYH;
import X.C0X32;
import X.C2256571DDw;
import X.C459680Htb;
import X.C830380Wb3;
import X.C847730X7g;
import X.C859540Xgz;
import X.C859550Xh0;
import Y.AObserverS250S0100000_20;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ezlist.EzListConfig;
import com.bytedance.ies.ezlist.adapter.EzListAdapter;
import com.bytedance.ies.ezviewmodel.list.EzListViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.DanmakuControlStruct;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes14.dex */
public final class DanmakuListDelegatePanel implements ViewModelStoreOwner, LifecycleOwner {
    public final DialogFragment a;
    public final boolean b;
    public final Lazy c;
    public RecyclerView d;
    public View e;
    public ImageView f;
    public TextView g;
    public boolean h;
    public boolean i;
    public final CompositeDisposable j;
    public final C830380Wb3 k;
    public OScrollStateHelper l;

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        Lifecycle lifecycle = this.a.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        return lifecycle;
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public final ViewModelStore getViewModelStore() {
        ViewModelStore viewModelStore = this.a.getViewModelStore();
        Intrinsics.checkNotNullExpressionValue(viewModelStore, "<get-viewModelStore>(...)");
        return viewModelStore;
    }

    public final Aweme LIZIZ() {
        return LIZLLL().i;
    }

    public final C0X32 LIZLLL() {
        return (C0X32) this.c.getValue();
    }

    public final int LIZ(String str) {
        int size = LIZLLL().getData().size();
        for (int i = 0; i < size; i++) {
            if (Intrinsics.areEqual(LIZLLL().getData().get(i).getDanmaKuId(), str)) {
                return i;
            }
        }
        return -1;
    }

    public final void LJ(Aweme aweme) {
        String aid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate aid=");
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        CrashlyticsWrapper.log("DanmakuListDelegatePanel", StringBuilderCache.release(sb));
        EventBusWrapper.register(this);
        if (aweme != null) {
            LIZLLL().i = aweme;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onNetStateChangeEvent(C459680Htb c459680Htb) {
        if (!this.h) {
            return;
        }
        if (NetworkStateManager.getInstance().LIZ()) {
            CrashlyticsWrapper.log("DanmakuListDelegatePanel", "Network available, retrying");
            LIZLLL().retry();
        }
        LJIIIIZZ(NetworkStateManager.getInstance().LIZ());
    }

    public final void LJIIIIZZ(boolean z) {
        Context contextLIZ;
        if (this.b) {
            Context context = this.a.getContext();
            if (context != null) {
                contextLIZ = ThemeHelperKt.LIZIZ(context);
            } else {
                return;
            }
        } else {
            Context context2 = this.a.getContext();
            if (context2 != null) {
                contextLIZ = ThemeHelperKt.LIZ(context2);
            } else {
                return;
            }
        }
        if (contextLIZ != null) {
            ALambdaS903S0100000_19 aLambdaS903S0100000_19 = new ALambdaS903S0100000_19(contextLIZ, 455);
            TextView textView = this.g;
            if (textView != null) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(contextLIZ, R.color.__res_0x7f060198));
            }
            if (this.i) {
                RecyclerView recyclerView = this.d;
                if (recyclerView != null) {
                    ViewExtensionsKt.makeGone(recyclerView);
                }
                View view = this.e;
                if (view != null) {
                    ViewExtensionsKt.LJIIIIZZ(view);
                }
                ImageView imageView = this.f;
                if (imageView != null) {
                    imageView.setImageDrawable((Drawable) aLambdaS903S0100000_19.invoke(Integer.valueOf(R.drawable.__res_0x7f0840be)));
                }
                TextView textView2 = this.g;
                if (textView2 != null) {
                    textView2.setText("暂时没有新的弹幕");
                    return;
                }
                return;
            }
            if (!z) {
                RecyclerView recyclerView2 = this.d;
                if (recyclerView2 != null) {
                    ViewExtensionsKt.makeGone(recyclerView2);
                }
                View view2 = this.e;
                if (view2 != null) {
                    ViewExtensionsKt.LJIIIIZZ(view2);
                }
                ImageView imageView2 = this.f;
                if (imageView2 != null) {
                    imageView2.setImageDrawable((Drawable) aLambdaS903S0100000_19.invoke(Integer.valueOf(R.drawable.__res_0x7f0840bf)));
                }
                TextView textView3 = this.g;
                if (textView3 == null) {
                    return;
                }
                textView3.setText("请检查网络后重试");
                return;
            }
            RecyclerView recyclerView3 = this.d;
            if (recyclerView3 != null) {
                ViewExtensionsKt.LJIIIIZZ(recyclerView3);
            }
            View view3 = this.e;
            if (view3 == null) {
                return;
            }
            ViewExtensionsKt.makeGone(view3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJI(View view) {
        long j;
        Class cls;
        DanmakuControlStruct danmakuControlStruct;
        Intrinsics.checkNotNullParameter(view, "view");
        CrashlyticsWrapper.log("DanmakuListDelegatePanel", "onViewCreated");
        this.h = true;
        Aweme awemeLIZIZ = LIZIZ();
        if (awemeLIZIZ != null && (danmakuControlStruct = awemeLIZIZ.danmakuControl) != null) {
            j = danmakuControlStruct.danmakuCnt;
        } else {
            j = 0;
        }
        LJII(view, String.valueOf(j));
        this.d = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fne);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.px2);
        this.f = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.px3);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.px4);
        RecyclerView recyclerView = this.d;
        if (recyclerView != null) {
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.a.getContext());
            linearLayoutManager.setRecycleChildrenOnDetach(true);
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        C847730X7g c847730X7g = new C847730X7g(1);
        DiffUtil.ItemCallback<DanmakuStruct> itemCallback = new DiffUtil.ItemCallback<DanmakuStruct>() { // from class: X.0X7r
            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areItemsTheSame(DanmakuStruct danmakuStruct, DanmakuStruct danmakuStruct2) {
                DanmakuStruct oldItem = danmakuStruct;
                DanmakuStruct newItem = danmakuStruct2;
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                return Intrinsics.areEqual(oldItem.getDanmaKuId(), newItem.getDanmaKuId());
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areContentsTheSame(DanmakuStruct danmakuStruct, DanmakuStruct danmakuStruct2) {
                DanmakuStruct oldItem = danmakuStruct;
                DanmakuStruct newItem = danmakuStruct2;
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                if (!Intrinsics.areEqual(oldItem.getDanmaKuId(), newItem.getDanmaKuId()) || !Intrinsics.areEqual(oldItem.getAid(), newItem.getAid()) || !Intrinsics.areEqual(oldItem.getUserId(), newItem.getUserId()) || oldItem.getOffsetTime() != newItem.getOffsetTime() || !Intrinsics.areEqual(oldItem.getText(), newItem.getText()) || oldItem.getStatus() != newItem.getStatus() || oldItem.getDiggType() != newItem.getDiggType() || oldItem.getDislikeType() != newItem.getDislikeType()) {
                    return false;
                }
                return true;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final Object getChangePayload(DanmakuStruct danmakuStruct, DanmakuStruct danmakuStruct2) {
                DanmakuStruct oldItem = danmakuStruct;
                DanmakuStruct newItem = danmakuStruct2;
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                int i = 0;
                if (oldItem.getDislikeType() != newItem.getDislikeType() && oldItem.getDiggType() != newItem.getDiggType()) {
                    if (newItem.getDiggType() != 1) {
                        i = 1;
                    }
                    return Integer.valueOf(i);
                }
                if (oldItem.getDislikeType() != newItem.getDislikeType()) {
                    return 1;
                }
                if (oldItem.getDiggType() != newItem.getDiggType()) {
                    return 0;
                }
                return null;
            }
        };
        if (this.b) {
            cls = C859540Xgz.class;
        } else {
            cls = C859550Xh0.class;
        }
        Integer num = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        EzListAdapter ezListAdapter = new EzListAdapter(new EzListConfig(c847730X7g, itemCallback, cls, null, null, null, null, 120), this);
        if (this.b) {
            ezListAdapter.getTypePool().getRealPool().register(DanmakuStruct.class, C0WYH.class, null);
        } else {
            ezListAdapter.getTypePool().getRealPool().register(DanmakuStruct.class, DanmakuListItemViewHolderLight.class, null);
        }
        C0X32 c0x32LIZLLL = LIZLLL();
        if (c0x32LIZLLL != null) {
            ezListAdapter.observeViewModel(c0x32LIZLLL);
            LIZLLL().observeLoadingMore(new DanmakuListDelegatePanel$observeListViewModel$1(this, null));
            LIZLLL().observeLoadSuccess(new DanmakuListDelegatePanel$observeListViewModel$2(this, null));
            LIZLLL().observeLoadError(new DanmakuListDelegatePanel$observeListViewModel$3(this, null));
        }
        ezListAdapter.LLLLLL(true, true);
        RecyclerView recyclerView2 = this.d;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(ezListAdapter);
        }
        RecyclerView recyclerView3 = this.d;
        if (recyclerView3 != null) {
            OScrollStateHelper oScrollStateHelper = new OScrollStateHelper(num, objArr2 == true ? 1 : 0, objArr == true ? 1 : 0, 7);
            oScrollStateHelper.LIZJ(recyclerView3);
            this.l = oScrollStateHelper;
        }
        LIZLLL().observeLoadSuccess(new DanmakuListDelegatePanel$onViewCreated$3(this, view, null));
        LIZLLL().d.observe(this, new AObserverS250S0100000_20(this, 10));
        LIZLLL().e.observe(this, new AObserverS250S0100000_20(this, 11));
        LIZLLL().g.observe(this, new AObserverS250S0100000_20(this, 12));
        EzListViewModel.refresh$default(LIZLLL(), false, 1, null);
        onNetStateChangeEvent(new C459680Htb());
        this.k.LIZ(new ALambdaS851S0100000_20(this, 340));
    }

    public DanmakuListDelegatePanel(DialogFragment hostFragment, boolean z) {
        Intrinsics.checkNotNullParameter(hostFragment, "hostFragment");
        this.a = hostFragment;
        this.b = z;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 341));
        this.j = new CompositeDisposable();
        this.k = new C830380Wb3();
    }

    public static void LJII(View view, String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("弹幕列表");
        spannableStringBuilder.setSpan(new StyleSpan(1), 0, spannableStringBuilder.length(), 17);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(' ');
        sb.append(str);
        sb.append((char) 26465);
        spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb));
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fnf);
        if (textView != null) {
            textView.setText(spannableStringBuilder);
        }
    }

    public final View LJFF(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (this.b) {
            i = R.layout.__res_0x7f0d1146;
        } else {
            i = R.layout.__res_0x7f0d1147;
        }
        View viewInflate = inflater.inflate(i, viewGroup);
        if (IPadCommonServiceDelegate.INSTANCE.isPad() && !this.b) {
            int iLJIILLIIL = C2256571DDw.LIZIZ.LJIILLIIL(false);
            ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = iLJIILLIIL;
            } else {
                layoutParams = new ViewGroup.LayoutParams(-1, iLJIILLIIL);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, layoutParams);
        }
        return viewInflate;
    }
}
