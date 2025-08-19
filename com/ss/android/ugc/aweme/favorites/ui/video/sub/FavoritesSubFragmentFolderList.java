package com.ss.android.ugc.aweme.favorites.ui.video.sub;

import X.AbstractC19259810Gj;
import X.C10GB;
import X.C1341480ku7;
import X.C19259310Ge;
import X.C19259410Gf;
import X.C2018807ol;
import Y.ACListenerS1S0301000_2;
import Y.ACListenerS50S0200000_38;
import Y.AConsumerS125S0100000_38;
import Y.ASListenerS26S0100000_38;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.indicator.IndicatorExternalsKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.experiment.ProfileCollectLargeFontModeExp;
import com.ss.android.ugc.aweme.favorites.api.FavoritesFolderApi;
import com.ss.android.ugc.aweme.favorites.event.FavoriteFolderRefreshEvent;
import com.ss.android.ugc.aweme.favorites.exp.FavoritesOptBySocialExp;
import com.ss.android.ugc.aweme.favorites.folder.FavoritesExternalKt;
import com.ss.android.ugc.aweme.favorites.folder.step.StepChooseVideos2Favorites;
import com.ss.android.ugc.aweme.favorites.ui.video.ActionsOnFavoritesVideos;
import com.ss.android.ugc.aweme.favorites.ui.video.sub.FavoritesSubFragmentVideoList;
import com.ss.android.ugc.aweme.feed.bl.VideoPreLoadHelper;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.DampReboundEdgeEffectFactory;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.EasyHorizontalLinearLayoutManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS115S0400000_38;
import kotlin.jvm.internal.ALambdaS261S0300000_38;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes33.dex */
public final class FavoritesSubFragmentFolderList extends Fragment implements SceneInterface {
    public static final /* synthetic */ int j = 0;
    public long c;
    public boolean d;
    public RecyclerView e;
    public C19259410Gf f;
    public boolean g;
    public final Lazy h;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/favorites/ui/video/sub/FavoritesSubFragmentFolderList";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FavoritesSubFragmentFolderList";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (this.g) {
            this.g = false;
            wV();
        }
    }

    public FavoritesSubFragmentFolderList() {
        super(R.layout.__res_0x7f0d32c4);
        this.d = true;
        new LinkedHashMap();
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 221));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        MutableLiveData<Map<Long, ActionsOnFavoritesVideos>> mutableLiveData;
        super.onDestroyView();
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
        C2018807ol c2018807olLIZ = C10GB.LIZ(this);
        if (c2018807olLIZ != null && (mutableLiveData = c2018807olLIZ.a) != null) {
            mutableLiveData.removeObserver((Observer) this.h.getValue());
        }
    }

    public final void vV() {
        MutableLiveData<Map<Long, ActionsOnFavoritesVideos>> mutableLiveData;
        Map<Long, ActionsOnFavoritesVideos> value;
        C2018807ol c2018807olLIZ = C10GB.LIZ(this);
        if (c2018807olLIZ != null && (mutableLiveData = c2018807olLIZ.a) != null && (value = mutableLiveData.getValue()) != null && !value.isEmpty()) {
            wV();
            EventBusWrapper.post(new FavoriteFolderRefreshEvent());
        }
    }

    public final void wV() {
        this.c = 0L;
        zV(true);
        uV(new ALambdaS869S0100000_38(this, 225), new ALambdaS869S0100000_38(this, 226), new ALambdaS869S0100000_38(this, 227), new ALambdaS922S0100000_38(this, 325));
    }

    public final void AV() {
        TextView textView;
        ImageView imageView;
        TextView textView2;
        TextView textView3;
        ImageView imageView2;
        int i;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            textView = (TextView) activity.findViewById(R.id._1_2_res_0x7f0ab7ba);
        } else {
            textView = null;
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            imageView = (ImageView) activity2.findViewById(R.id.mzj);
        } else {
            imageView = null;
        }
        FragmentActivity activity3 = getActivity();
        if (activity3 != null) {
            textView2 = (TextView) activity3.findViewById(R.id._1_3_res_0x7f0ab7bb);
        } else {
            textView2 = null;
        }
        int i2 = 4;
        if (textView2 != null) {
            textView2.setVisibility(4);
        }
        FragmentActivity activity4 = getActivity();
        if (activity4 != null) {
            textView3 = (TextView) activity4.findViewById(R.id._1_1_res_0x7f0ab7b9);
        } else {
            textView3 = null;
        }
        FragmentActivity activity5 = getActivity();
        if (activity5 != null) {
            imageView2 = (ImageView) activity5.findViewById(R.id.mzh);
        } else {
            imageView2 = null;
        }
        FragmentActivity activity6 = getActivity();
        if (activity6 != null) {
            activity6.findViewById(R.id.mzi);
        }
        if (ProfileCollectLargeFontModeExp.LIZ()) {
            if (textView != null) {
                ProfileLargeFontModeUtil.LIZ.getClass();
                textView.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
            }
            if (imageView != null) {
                ProfileLargeFontModeUtil.LIZ.getClass();
                IndicatorExternalsKt.LIZ(imageView, ProfileLargeFontModeUtil.LJIIZILJ(24) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                ProfileLargeFontModeUtil.LIZ.getClass();
                PandaViewUtils.LJIILIIL(imageView, ProfileLargeFontModeUtil.LJIIZILJ(24) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            if (imageView2 != null) {
                ProfileLargeFontModeUtil.LIZ.getClass();
                IndicatorExternalsKt.LIZ(imageView2, ProfileLargeFontModeUtil.LJIIZILJ(34));
                ProfileLargeFontModeUtil.LIZ.getClass();
                PandaViewUtils.LJIILIIL(imageView2, ProfileLargeFontModeUtil.LJIIZILJ(24));
            }
        }
        if (textView2 != null) {
            textView2.setText("全部收藏夹");
        }
        if (textView != null) {
            if (FavoritesOptBySocialExp.LIZ()) {
                i = 8;
            } else {
                i = 4;
            }
            textView.setVisibility(i);
        }
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        if (imageView2 != null) {
            if (FavoritesOptBySocialExp.LIZ()) {
                i2 = 8;
            }
            imageView2.setVisibility(i2);
        }
        if (textView3 != null) {
            textView3.setBackground(null);
            textView3.setText("新建");
            textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView3.getContext(), R.color.__res_0x7f060156));
            textView3.setVisibility(0);
            ViewGroup.LayoutParams layoutParams = textView3.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && FavoritesOptBySocialExp.LIZ()) {
                ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = 0;
                textView3.requestLayout();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS50S0200000_38(textView3, this, 5));
        }
    }

    @Subscribe
    public void onCollectEvent(C1341480ku7 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.g = true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        Map<Long, ActionsOnFavoritesVideos> value;
        super.onHiddenChanged(z);
        if (!z) {
            AV();
            if (this.g) {
                this.g = false;
                wV();
            } else {
                vV();
            }
            C2018807ol c2018807olLIZ = C10GB.LIZ(this);
            if (c2018807olLIZ != null && (value = c2018807olLIZ.a.getValue()) != null) {
                value.clear();
            }
        }
    }

    public final void zV(boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = getView();
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.px5);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        DmtLoadingLayout dmtLoadingLayout = (DmtLoadingLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (dmtLoadingLayout == null) {
            return;
        }
        if (z) {
            dmtLoadingLayout.setVisibility(0);
        } else {
            if (dmtLoadingLayout.getVisibility() != 0) {
                return;
            }
            dmtLoadingLayout.setVisibility(8);
        }
    }

    public final void xV(boolean z, boolean z2) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int i;
        C19259410Gf c19259410Gf;
        View view = getView();
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hof)) != null) {
            if (z) {
                if (this.c == 0 && (c19259410Gf = this.f) != null) {
                    c19259410Gf.LLLLIL(CollectionsKt__CollectionsKt.emptyList(), true);
                }
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id._18s_res_0x7f0ab737);
                if (textView != null) {
                    if (z2) {
                        i = R.string.__res_0x7f11134a;
                    } else {
                        i = R.string.__res_0x7f117c7e;
                    }
                    textView.setText(getString(i));
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                return;
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() != 0) {
                return;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.10Gu] */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.10Gf, X.10Gj] */
    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        MutableLiveData<Map<Long, ActionsOnFavoritesVideos>> mutableLiveData;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        AV();
        View view2 = getView();
        if (view2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.vqx);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.e = recyclerView;
        if (recyclerView != null) {
            recyclerView.setItemViewCacheSize(8);
        }
        RecyclerView recyclerView2 = this.e;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        RecyclerView recyclerView3 = this.e;
        if (recyclerView3 != null) {
            recyclerView3.setEdgeEffectFactory(new DampReboundEdgeEffectFactory());
        }
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        ?? r3 = new AbstractC19259810Gj<FavoritesFolderInfo, C19259310Ge>(context, new ArrayList(), new Function3<FavoritesFolderInfo, View, Integer, Unit>() { // from class: X.10Gu
            @Override // kotlin.jvm.functions.Function3
            public final Unit invoke(FavoritesFolderInfo favoritesFolderInfo, View view3, Integer num) {
                FragmentTransaction fragmentTransactionBeginTransaction;
                FavoritesFolderInfo folder = favoritesFolderInfo;
                int iIntValue = num.intValue();
                Intrinsics.checkNotNullParameter(folder, "folder");
                Fragment fragment = this.a;
                Intrinsics.checkNotNullParameter(fragment, "<this>");
                FavoritesSubFragmentVideoList favoritesSubFragmentVideoListLIZ = C19260810Gt.LIZ(0L, folder, null, "favorite_page", null, 501);
                FragmentManager fragmentManager = fragment.getFragmentManager();
                if (fragmentManager != null && (fragmentTransactionBeginTransaction = fragmentManager.beginTransaction()) != null) {
                    fragmentTransactionBeginTransaction.add(R.id.ib0, favoritesSubFragmentVideoListLIZ, "FFFVideoList");
                    fragmentTransactionBeginTransaction.hide(fragment);
                    fragmentTransactionBeginTransaction.addToBackStack(null);
                    fragmentTransactionBeginTransaction.commit();
                }
                C10H8.LJ(folder, iIntValue);
                return Unit.INSTANCE;
            }
        }) { // from class: X.10Gf
            public final Context f;
            public final Function3<FavoritesFolderInfo, View, Integer, Unit> g;
            public final Lazy h;

            @Override // X.AbstractC19259810Gj, androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                return this.a.size();
            }

            @Override // X.AbstractC19259810Gj, androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onAttachedToRecyclerView(RecyclerView recyclerView4) {
                Intrinsics.checkNotNullParameter(recyclerView4, "recyclerView");
                super.onAttachedToRecyclerView(recyclerView4);
                recyclerView4.addOnScrollListener(new ASListenerS26S0100000_38(this, 0));
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.f), R.layout.__res_0x7f0d3315, parent, false);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.f, R.color.BGCard));
                gradientDrawable.setCornerRadius(((Number) this.h.getValue()).floatValue());
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackground(gradientDrawable);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C19259310Ge(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.g);
            }

            /* JADX WARN: Type inference failed for: r0v10, types: [X.10GQ] */
            @Override // X.AbstractC19259810Gj, androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                ViewGroup.MarginLayoutParams marginLayoutParams;
                final C19259310Ge holder = (C19259310Ge) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                FavoritesFolderInfo info = (FavoritesFolderInfo) this.a.get(i);
                holder.getClass();
                Intrinsics.checkNotNullParameter(info, "info");
                holder.i = info;
                holder.l.i = info.getId();
                holder.l.LJIIJJI();
                TextView textView = holder.d;
                if (textView != null) {
                    textView.setText(info.getName());
                }
                if (FavoritesOptBySocialExp.LIZ() && info.isPrivate()) {
                    ImageView imageView = holder.f;
                    if (imageView != null) {
                        imageView.setVisibility(0);
                    }
                } else {
                    ImageView imageView2 = holder.f;
                    if (imageView2 != null) {
                        imageView2.setVisibility(4);
                    }
                }
                TextView textView2 = holder.e;
                if (textView2 != null) {
                    textView2.setText(String.valueOf(info.getVideosCount()));
                }
                View view3 = holder.c;
                if (view3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS1S0301000_2(i, holder, view3, info, 5));
                }
                C19260510Gq c19260510Gq = null;
                if (i == 0) {
                    ViewGroup.LayoutParams layoutParams = holder.a.getLayoutParams();
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(holder.a, marginLayoutParams);
                    }
                }
                RecyclerView recyclerView4 = holder.g;
                if (recyclerView4 != null) {
                    ViewParent parent = recyclerView4.getParent();
                    if (parent != null) {
                        parent.requestDisallowInterceptTouchEvent(true);
                    }
                    holder.g.setEdgeEffectFactory(new DampReboundEdgeEffectFactory());
                    Context context2 = holder.h;
                    Intrinsics.checkNotNullExpressionValue(context2, "context");
                    holder.j = new C19260510Gq(context2, new InterfaceC1477705jg() { // from class: X.10GQ
                        @Override // X.InterfaceC1477705jg
                        public final /* synthetic */ void onClickDiggItem(View view4, Aweme aweme, int i2) {
                        }

                        @Override // X.InterfaceC1477705jg
                        public final /* synthetic */ void onClickWithType(View view4, Aweme aweme, String str, int i2) {
                        }

                        @Override // X.InterfaceC1477705jg
                        public final void onClick(View view4, Aweme aweme, String str) {
                            FragmentActivity fragmentActivity;
                            String aid;
                            C19259310Ge c19259310Ge = holder;
                            Context context3 = c19259310Ge.h;
                            FavoritesFolderInfo favoritesFolderInfo = null;
                            if (!(context3 instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context3) == null) {
                                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                                if (currentActivity instanceof FragmentActivity) {
                                    fragmentActivity = (FragmentActivity) currentActivity;
                                } else {
                                    fragmentActivity = null;
                                }
                            }
                            if (aweme != null) {
                                aid = aweme.getAid();
                            } else {
                                aid = null;
                            }
                            if (Intrinsics.areEqual(aid, "folder_fake_item_aid")) {
                                C10GE c10ge = C19253310Dw.LIZ;
                                C10GE c10geLIZ = C10GF.LIZ();
                                c10geLIZ.LJIILIIL = true;
                                FavoritesFolderInfo favoritesFolderInfo2 = c19259310Ge.i;
                                if (favoritesFolderInfo2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("folderInfo");
                                } else {
                                    favoritesFolderInfo = favoritesFolderInfo2;
                                }
                                c10geLIZ.LJIIIIZZ = favoritesFolderInfo;
                                c10geLIZ.LJIIZILJ.putString("mob_panel_enter_from", "favorite_page");
                                c10geLIZ.LJIIZILJ.putString("mob_panel_evoke_by", "add_video1");
                                StepChooseVideos2Favorites stepChooseVideos2Favorites = StepChooseVideos2Favorites.LJFF;
                                FavoritesExternalKt.LIZ(stepChooseVideos2Favorites, new ALambdaS563S0200000_38(fragmentActivity, c19259310Ge, 29), null, null, null);
                                Intrinsics.checkNotNullParameter(stepChooseVideos2Favorites, "<set-?>");
                                c10geLIZ.LIZ = stepChooseVideos2Favorites;
                                C19253310Dw.LIZ = c10geLIZ;
                                c10geLIZ.LIZ.LJ();
                                return;
                            }
                            if (aweme == null) {
                                return;
                            }
                            if (!NetworkStateManager.getInstance().LIZ()) {
                                DmtToast.makeNeutralToast(c19259310Ge.h, R.string.network_unavailable).show();
                                return;
                            }
                            C562600LvD.LIZ = c19259310Ge.l;
                            FavoritesExternalKt.LJ(view4, fragmentActivity, new ALambdaS261S0300000_38(aweme, c19259310Ge, fragmentActivity, 11));
                            VideoPreLoadHelper.LIZ(aweme);
                        }
                    });
                    C1315180kDh.LIZIZ(holder.g, holder, 4, true);
                    RecyclerView recyclerView5 = holder.g;
                    C19260510Gq c19260510Gq2 = holder.j;
                    if (c19260510Gq2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("videoListAdapter");
                    } else {
                        c19260510Gq = c19260510Gq2;
                    }
                    recyclerView5.setAdapter(c19260510Gq);
                    RecyclerView recyclerView6 = holder.g;
                    Context context3 = holder.h;
                    Intrinsics.checkNotNullExpressionValue(context3, "context");
                    recyclerView6.setLayoutManager(new EasyHorizontalLinearLayoutManager(context3));
                    holder.k.sendRequest(1);
                }
                super.onBindViewHolder(holder, i);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(data);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(onFolderClickListener, "onFolderClickListener");
                this.f = context;
                this.g = onFolderClickListener;
                this.h = FavoritesExternalKt.LIZLLL(AFLambdaS297S0000000_1.get$arr$(268));
            }
        };
        this.f = r3;
        r3.d = new ALambdaS922S0100000_38(this, 323);
        RecyclerView recyclerView4 = this.e;
        if (recyclerView4 != null) {
            recyclerView4.setAdapter(this.f);
        }
        wV();
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        C2018807ol c2018807olLIZ = C10GB.LIZ(this);
        if (c2018807olLIZ != null && (mutableLiveData = c2018807olLIZ.a) != null) {
            mutableLiveData.observeForever((Observer) this.h.getValue());
        }
    }

    public final void uV(Function0 function0, Function0 function02, Function0 function03, Function1 function1) {
        FavoritesFolderApi.LIZJ(0, this.c, null, null, null, null, null, 125).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS115S0400000_38(this, (FavoritesSubFragmentFolderList) function03, (Function0<Unit>) function1, (Function1<? super List<FavoritesFolderInfo>, Unit>) function0, (Function0<Unit>) 5), 55), new AConsumerS125S0100000_38((Function1) new ALambdaS261S0300000_38(this, (FavoritesSubFragmentFolderList) function02, (Function0<Unit>) function03, (Function0<Unit>) 10), 55));
    }
}
