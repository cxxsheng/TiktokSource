package com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.profile;

import X.AbstractActivityC706820RhF;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C855190XZy;
import Y.ACListenerS16S0200000_2;
import Y.AComparatorS73S0000000_20;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tabs.DuxTabLayout;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aha.util.recyclerview.SimpleItemViewBinder;
import com.bytedance.ies.ugc.aha.util.recyclerview.SimpleListAdapter;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.property.EnableLargeTransactionNotReplaceIntent;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.profile.CoverTitleModificationExperiment;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.profile.FixCover2ColumnPreview;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class NewCoverPreviewActivity extends AbstractActivityC706820RhF {
    public final Intent j = new Intent();

    @Override // X.AbstractActivityC706820RhF
    public final void l4(boolean z, boolean z2) {
    }

    @Override // X.AbstractActivityC706820RhF
    public final void n4() {
    }

    @Override // X.AbstractActivityC706820RhF
    public final void q4(boolean z) {
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.getClass();
            LargeTransaction.LIZ(this);
        }
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // X.AbstractActivityC706820RhF, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.edi.new4.pre2.pr.NewCoverPreviewActivity", "com_ss_android_ugc_aweme_shortvideo_edit_newcover_preview_profile_NewCoverPreviewActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sho.edi.new4.pre2.pr.NewCoverPreviewActivity", "com_ss_android_ugc_aweme_shortvideo_edit_newcover_preview_profile_NewCoverPreviewActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        if (EnableLargeTransaction.LIZ()) {
            Intent intent2 = new Intent();
            LargeTransaction.LIZ.getClass();
            LargeTransaction.LIZLLL(this, intent, intent2, null, true);
            if (EnableLargeTransactionNotReplaceIntent.LIZ() && intent2.getExtras() != null) {
                intent = intent2;
            }
        }
        super.onNewIntent(intent);
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction largeTransaction = LargeTransaction.LIZ;
            if (!EnableLargeTransaction.LIZ() || !EnableLargeTransactionNotReplaceIntent.LIZ() || this.j.getExtras() == null) {
                Intrinsics.checkNotNull(getIntent());
            }
            largeTransaction.getClass();
            LargeTransaction.LJIIL(this, outState);
        }
    }

    @Override // X.AbstractActivityC706820RhF, com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws Resources.NotFoundException {
        ViewGroup.LayoutParams layoutParams;
        String name = NewCoverPreviewActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction largeTransaction = LargeTransaction.LIZ;
            Intent intent = getIntent();
            Intent intent2 = this.j;
            largeTransaction.getClass();
            LargeTransaction.LIZLLL(this, intent, intent2, bundle, true);
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0131);
        String stringExtra = getIntent().getStringExtra("preview_path");
        String str = "";
        if (stringExtra == null) {
            stringExtra = "";
        }
        String stringExtra2 = getIntent().getStringExtra("desc");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        boolean booleanExtra = getIntent().getBooleanExtra("is_vertical", false);
        int intExtra = getIntent().getIntExtra("init_index", 0);
        String stringExtra3 = getIntent().getStringExtra(MiPushMessage.KEY_TITLE);
        if (stringExtra3 != null) {
            str = stringExtra3;
        }
        final C855190XZy c855190XZy = new C855190XZy(stringExtra, stringExtra2, booleanExtra, intExtra, str, null);
        int statusBarHeight = StatusBarUtils.getStatusBarHeight(this);
        View viewFindViewById = findViewById(R.id.v0__res_0x7f0a901a);
        if (viewFindViewById != null) {
            layoutParams = viewFindViewById.getLayoutParams();
        } else {
            layoutParams = null;
        }
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = statusBarHeight;
        DuxTabLayout duxTabLayout = (DuxTabLayout) findViewById(R.id.zvb);
        if (duxTabLayout != null) {
            ViewPager viewPager = (ViewPager) findViewById(R.id.viewpager);
            final Context context = duxTabLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            PagerAdapter pagerAdapter = new PagerAdapter(context, c855190XZy) { // from class: X.0XZX
                public final Context a;
                public final C855190XZy b;
                public final SparseArray<View> c;

                @Override // androidx.viewpager.widget.PagerAdapter
                public final int getCount() {
                    return 2;
                }

                public final C855240Xa3 LJJ() {
                    try {
                        Context context2 = this.a;
                        Configuration configuration = new Configuration(this.a.getResources().getConfiguration());
                        configuration.uiMode = (configuration.uiMode & (-49)) | 32;
                        Context contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext(context2, configuration);
                        Intrinsics.checkNotNull(contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext);
                        C855240Xa3 c855240Xa3 = new C855240Xa3(contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext);
                        c855240Xa3.LIZ(this.b);
                        return c855240Xa3;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.new4.pre2.pr.PreviewPagerAdapter", "forceDarkMode", "java/lang/Exception", ProfileManager.VERSION);
                        C855240Xa3 c855240Xa32 = new C855240Xa3(this.a);
                        c855240Xa32.LIZ(this.b);
                        return c855240Xa32;
                    }
                }

                @Override // androidx.viewpager.widget.PagerAdapter
                public final CharSequence getPageTitle(int i) {
                    if (((Boolean) CoverTitleModificationExperiment.LIZ.getValue()).booleanValue()) {
                        if (i != 0) {
                            return "双列布局";
                        }
                        return "个人页";
                    }
                    if (i != 0) {
                        return "双列";
                    }
                    return "个人页";
                }

                @Override // androidx.viewpager.widget.PagerAdapter
                public final boolean isViewFromObject(View p0, Object p1) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    Intrinsics.checkNotNullParameter(p1, "p1");
                    return Intrinsics.areEqual(p0, p1);
                }

                {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(c855190XZy, "coverInfo");
                    this.a = context;
                    this.b = c855190XZy;
                    this.c = new SparseArray<>();
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v8, types: [T, X.0Xa3] */
                /* JADX WARN: Type inference failed for: r5v2, types: [android.view.View] */
                /* JADX WARN: Type inference failed for: r5v4, types: [X.03wj, android.view.View] */
                @Override // androidx.viewpager.widget.PagerAdapter
                public final Object instantiateItem(ViewGroup container, int i) {
                    C855240Xa3 c855240Xa3LJJ;
                    Object objPrevious;
                    UrlModel cover;
                    Intrinsics.checkNotNullParameter(container, "container");
                    View view = this.c.get(i);
                    if (view != null && view.getParent() == null) {
                        container.addView(view);
                        return view;
                    }
                    if (i == 0) {
                        ?? c1049003wj = new C1049003wj(this.a, null, 0);
                        C855190XZy coverInfo = this.b;
                        Intrinsics.checkNotNullParameter(coverInfo, "coverInfo");
                        c1049003wj.a = coverInfo.LIZ;
                        User curUser = AccountProxyService.get().userService().getCurUser();
                        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1049003wj, R.id.avatar);
                        if (smartImageView != null) {
                            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(curUser.getAvatarMedium()));
                            lightenImageRequestBuilderLoad.with(c1049003wj.getContext());
                            lightenImageRequestBuilderLoad.into(smartImageView);
                            lightenImageRequestBuilderLoad.display();
                        }
                        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1049003wj, R.id.ob2);
                        if (textView != null) {
                            textView.setText(curUser.getNickname());
                        }
                        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1049003wj, R.id.gp__res_0x7f0a2f8d);
                        if (textView2 != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("抖音号 ");
                            sb.append(C10W6.LIZLLL(curUser));
                            textView2.setText(StringBuilderCache.release(sb));
                        }
                        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1049003wj, R.id.recycler_view);
                        c855240Xa3LJJ = c1049003wj;
                        if (recyclerView != null) {
                            recyclerView.setLayoutManager(new GridLayoutManager(recyclerView.getContext(), 3));
                            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(recyclerView, new View.OnTouchListener() { // from class: X.0XZY
                                @Override // android.view.View.OnTouchListener
                                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                                    return true;
                                }
                            });
                            SimpleListAdapter simpleListAdapter = new SimpleListAdapter(MapsKt__MapsJVMKt.mapOf(new Pair(C855020XZh.class, new SimpleItemViewBinder<C855020XZh, C855040XZj>() { // from class: X.0XZe
                                public static final /* synthetic */ int LIZIZ = 0;

                                @Override // com.bytedance.ies.ugc.aha.util.recyclerview.SimpleItemViewBinder
                                public final RecyclerView.ViewHolder createViewHolder(ViewGroup parent) throws Throwable {
                                    Intrinsics.checkNotNullParameter(parent, "parent");
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1e64, parent, false);
                                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                                    return new C855040XZj(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                                }

                                @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
                                public final boolean areContentsTheSame(Object obj, Object obj2) {
                                    C855020XZh oldItem = (C855020XZh) obj;
                                    C855020XZh newItem = (C855020XZh) obj2;
                                    Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                                    Intrinsics.checkNotNullParameter(newItem, "newItem");
                                    return Intrinsics.areEqual(oldItem.LIZ, newItem.LIZ);
                                }

                                @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
                                public final boolean areItemsTheSame(Object obj, Object obj2) {
                                    C855020XZh oldItem = (C855020XZh) obj;
                                    C855020XZh newItem = (C855020XZh) obj2;
                                    Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                                    Intrinsics.checkNotNullParameter(newItem, "newItem");
                                    return Intrinsics.areEqual(oldItem.LIZ, newItem.LIZ);
                                }

                                @Override // com.bytedance.ies.ugc.aha.util.recyclerview.SimpleItemViewBinder
                                public final void bindViewHolder(C855020XZh c855020XZh, RecyclerView.ViewHolder viewHolder) {
                                    int i2;
                                    C855020XZh model = c855020XZh;
                                    C855040XZj viewHolder2 = (C855040XZj) viewHolder;
                                    Intrinsics.checkNotNullParameter(model, "model");
                                    Intrinsics.checkNotNullParameter(viewHolder2, "viewHolder");
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder2.a, R.id.xcm);
                                    if (model.LIZLLL) {
                                        i2 = 0;
                                    } else {
                                        i2 = 8;
                                    }
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i2);
                                    ViewExtensionsKt.LJIIJJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder2.a, R.id.zzv), model.LIZJ);
                                    File file = model.LIZIZ;
                                    if (file != null) {
                                        Lighten.LIZ().LIZLLL(Uri.fromFile(file));
                                        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(file);
                                        lightenImageRequestBuilderLoad2.into((ISmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder2.a, R.id.cover));
                                        lightenImageRequestBuilderLoad2.display();
                                        return;
                                    }
                                    LightenImageRequestBuilder lightenImageRequestBuilderLoad3 = Lighten.load(C2227308hI.LIZ(model.LIZ));
                                    lightenImageRequestBuilderLoad3.into((ISmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewHolder2.a, R.id.cover));
                                    lightenImageRequestBuilderLoad3.display();
                                }
                            })));
                            recyclerView.setAdapter(simpleListAdapter);
                            List<Aweme> postCacheFeedItemList = ProfileServiceImpl.LIZ().getPostCacheFeedItemList();
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(postCacheFeedItemList, 10));
                            for (Aweme aweme : postCacheFeedItemList) {
                                Video video = aweme.getVideo();
                                if (video != null) {
                                    cover = video.getCover();
                                } else {
                                    cover = null;
                                }
                                arrayList.add(new C855020XZh(cover, null, aweme.isTop(), true));
                            }
                            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.take(arrayList, 8));
                            if (mutableList.size() > 1) {
                                CollectionsKt__MutableCollectionsJVMKt.sortWith(mutableList, new AComparatorS73S0000000_20(12));
                            }
                            ListIterator listIterator = mutableList.listIterator(mutableList.size());
                            while (true) {
                                if (listIterator.hasPrevious()) {
                                    objPrevious = listIterator.previous();
                                    if (((C855020XZh) objPrevious).LIZJ) {
                                        break;
                                    }
                                } else {
                                    objPrevious = null;
                                    break;
                                }
                            }
                            mutableList.add(CollectionsKt___CollectionsKt.indexOf((List<? extends Object>) mutableList, objPrevious) + 1, new C855020XZh(null, new File(c1049003wj.a), false, false));
                            simpleListAdapter.submitList(CollectionsKt___CollectionsKt.toList(mutableList));
                            c855240Xa3LJJ = c1049003wj;
                        }
                    } else if (((Boolean) FixCover2ColumnPreview.LIZ.getValue()).booleanValue()) {
                        CallScope callScope = new CallScope();
                        AwemePaasTargetUtilsKt.getCurrentAppTarget();
                        if (!callScope.getHasMatched()) {
                            callScope.getCallResult().value = LJJ();
                        }
                        c855240Xa3LJJ = (View) callScope.getCallResult().value;
                    } else {
                        c855240Xa3LJJ = LJJ();
                    }
                    this.c.put(i, c855240Xa3LJJ);
                    container.addView(c855240Xa3LJJ);
                    return c855240Xa3LJJ;
                }

                @Override // androidx.viewpager.widget.PagerAdapter
                public final void destroyItem(ViewGroup container, int i, Object obj) {
                    Intrinsics.checkNotNullParameter(container, "container");
                    Intrinsics.checkNotNullParameter(obj, "obj");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, (View) obj);
                }
            };
            if (viewPager != null) {
                viewPager.setAdapter(pagerAdapter);
            }
            duxTabLayout.setupWithViewPager(viewPager);
            DuxTabLayout.Tab tabLJIIJ = duxTabLayout.LJIIJ(c855190XZy.LIZLLL);
            if (tabLJIIJ != null) {
                tabLJIIJ.LIZ();
            }
        }
        View viewFindViewById2 = findViewById(R.id.b5b);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS16S0200000_2(viewFindViewById2, this, 1305));
        }
        View viewFindViewById3 = findViewById(R.id.back_btn);
        if (viewFindViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, new ACListenerS16S0200000_2(viewFindViewById3, this, 1306));
        }
        View viewFindViewById4 = findViewById(R.id.wsi);
        if (viewFindViewById4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById4, new ACListenerS16S0200000_2(viewFindViewById4, this, 1307));
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), NewCoverPreviewActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
