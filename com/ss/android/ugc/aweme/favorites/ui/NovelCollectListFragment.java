package com.ss.android.ugc.aweme.favorites.ui;

import X.AbstractC1023460cdB;
import X.C08T2;
import X.C10HT;
import X.C2224708gs;
import X.InterfaceC817150Vuo;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.titlebar.NormalTitleBar;
import com.bytedance.ies.dmt.ui.titlebar.TextTitleBar;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.novel.NovelProfileService;
import com.bytedance.novel.open_novel_api.profile.INovelProfileService;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.favorites.model.NovelCollectModel;
import com.ss.android.ugc.aweme.favorites.ui.NovelCollectListFragment;
import com.ss.android.ugc.aweme.profile.model.NovelCollectStruct;
import com.ss.android.ugc.aweme.profile.model.NovelListCollectionResponse;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.music_legacy.MusicProviderConfig;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS137S0101000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class NovelCollectListFragment extends C10HT {
    public NormalTitleBar A;
    public TextTitleBar B;
    public LinearLayout C;
    public ConstraintLayout D;
    public final Lazy z = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 219));

    public int SV() {
        return 0;
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe, X.C10OS
    public final void clearData() {
    }

    @Override // X.C10HT, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/favorites/ui/NovelCollectListFragment";
    }

    @Override // X.C10HT, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "NovelCollectListFragment";
    }

    @Override // X.C10HT
    public final BaseAdapter<?> IV() {
        return VV();
    }

    public C2224708gs RV() {
        return new C2224708gs();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        refreshData();
    }

    public String TV() {
        String string = getString(R.string.__res_0x7f1115a6);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public String UV() {
        String string = getString(R.string.__res_0x7f11159c);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final C2224708gs VV() {
        return (C2224708gs) this.z.getValue();
    }

    public String WV() {
        String string = getString(R.string.__res_0x7f111598);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // X.C10HT
    public final View createEmptyView() {
        if (getActivity() == null) {
            return null;
        }
        return super.createEmptyView();
    }

    @Override // X.C10HT, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.v.unBindModel();
    }

    @Override // X.C10HT
    public final void HV() {
        BaseListPresenter<AbstractC1023460cdB> baseListPresenter = this.v;
        if (baseListPresenter != null) {
            NovelCollectModel novelCollectModel = new NovelCollectModel(this.p, this.q);
            if (this.w) {
                novelCollectModel.b = "click_video_history";
                novelCollectModel.d = SV();
            }
            baseListPresenter.bindModel(novelCollectModel);
        }
    }

    @Override // X.C10HT
    public final void loadMore() {
        BaseListPresenter<AbstractC1023460cdB> baseListPresenter = this.v;
        if (baseListPresenter != null) {
            baseListPresenter.sendRequest(4);
        }
    }

    @Override // X.C10HT
    public final void refreshData() {
        BaseListPresenter<AbstractC1023460cdB> baseListPresenter = this.v;
        if (baseListPresenter != null) {
            baseListPresenter.sendRequest(1);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (!z && this.w) {
            refreshData();
            String tabName = WV();
            Intrinsics.checkNotNullParameter(tabName, "tabName");
        }
    }

    public void XV(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        INovelProfileService iNovelProfileServiceLJ = NovelProfileService.LJ();
        if (iNovelProfileServiceLJ != null && iNovelProfileServiceLJ.LIZ()) {
            this.D = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.xyo);
            this.C = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.se6);
            ConstraintLayout constraintLayout = this.D;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(0);
            }
            LinearLayout linearLayout = this.C;
            if (linearLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS40S0100000_2(this, 2017));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void YV(Context context) {
        NovelListCollectionResponse novelListCollectionResponse;
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = new StringBuilder();
        AbstractC1023460cdB model = this.v.getModel();
        String strLJJLIIIJLLLLLLLZ = null;
        if ((model instanceof NovelCollectModel) && model != null && (novelListCollectionResponse = (NovelListCollectionResponse) model.getData()) != null) {
            strLJJLIIIJLLLLLLLZ = novelListCollectionResponse.LJJLIIIJLLLLLLLZ();
        }
        sb.append(strLJJLIIIJLLLLLLLZ);
        SmartRouter.buildRoute(context, sb.toString()).open();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C10HT, X.C0XH9
    public final void showLoadError(Exception exc) {
        NovelListCollectionResponse novelListCollectionResponse;
        List<NovelCollectStruct> listLJJLIIIJLJLI;
        AbstractC1023460cdB model = this.v.getModel();
        if ((model instanceof NovelCollectModel) && model != null && (novelListCollectionResponse = (NovelListCollectionResponse) model.getData()) != null && (listLJJLIIIJLJLI = novelListCollectionResponse.LJJLIIIJLJLI()) != null && !listLJJLIIIJLJLI.isEmpty()) {
            VV().clearData();
        }
        super.showLoadError(exc);
    }

    @Override // X.C10HT, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (this.w) {
            String tabName = WV();
            Intrinsics.checkNotNullParameter(tabName, "tabName");
        }
        INovelProfileService iNovelProfileServiceLJ = NovelProfileService.LJ();
        if (iNovelProfileServiceLJ != null) {
            iNovelProfileServiceLJ.LIZLLL();
        }
        if (this.r) {
            VV().y = new C08T2() { // from class: com.ss.android.ugc.aweme.favorites.ui.NovelCollectListFragment$bindEvent$1
                @Override // X.C08T2
                public final void LIZ(View view2, int i, NovelCollectStruct novelCollectStruct) {
                    Intrinsics.checkNotNullParameter(view2, "view");
                    AbstractC1023460cdB model = this.LIZ.v.getModel();
                    if ((model instanceof NovelCollectModel) && model != null) {
                        NovelCollectModel.LJIIJJI(ViewUtils.getActivity(view2), novelCollectStruct, new ALambdaS137S0101000_38(this.LIZ, i, 2));
                    }
                }
            };
        }
    }

    @Override // X.C10HT, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewFindViewById;
        DmtTextView endText;
        DmtTextView titleView;
        DmtTextView endText2;
        DmtTextView endText3;
        DmtTextView endText4;
        View viewFindViewById2;
        NormalTitleBar normalTitleBar;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (getActivity() instanceof UserFavoritesNewActivity) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                normalTitleBar = (NormalTitleBar) activity.findViewById(R.id.title_bar);
            } else {
                normalTitleBar = null;
            }
            this.A = normalTitleBar;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d32d8, viewGroup, false);
        TextTitleBar textTitleBar = (TextTitleBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0m__res_0x7f0aad7b);
        this.B = textTitleBar;
        if (textTitleBar != null) {
            textTitleBar.setVisibility(0);
        }
        NormalTitleBar normalTitleBar2 = this.A;
        if (normalTitleBar2 != null) {
            normalTitleBar2.setVisibility(8);
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null && (viewFindViewById2 = activity2.findViewById(R.id._0n__res_0x7f0aada2)) != null) {
            viewFindViewById2.setVisibility(8);
        }
        TextTitleBar textTitleBar2 = this.B;
        if (textTitleBar2 != null && (endText4 = textTitleBar2.getEndText()) != null) {
            endText4.setText(UV());
        }
        TextTitleBar textTitleBar3 = this.B;
        if (textTitleBar3 != null && (endText3 = textTitleBar3.getEndText()) != null) {
            endText3.setTypeface(Typeface.defaultFromStyle(0));
        }
        TextTitleBar textTitleBar4 = this.B;
        if (textTitleBar4 != null && (endText2 = textTitleBar4.getEndText()) != null) {
            endText2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.TextPrimary));
        }
        TextTitleBar textTitleBar5 = this.B;
        if (textTitleBar5 != null && (titleView = textTitleBar5.getTitleView()) != null) {
            titleView.setText(TV());
        }
        TextTitleBar textTitleBar6 = this.B;
        if (textTitleBar6 != null) {
            textTitleBar6.setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.0jnO
                @Override // X.InterfaceC817150Vuo
                public final void onEndBtnClick(View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                }

                @Override // X.InterfaceC817150Vuo
                public final void onBackClick(View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    FragmentActivity activity3 = this.a.getActivity();
                    if (activity3 != null) {
                        activity3.finish();
                    }
                }
            });
        }
        DebounceOnClickListener debounceOnClickListener = new DebounceOnClickListener() { // from class: X.10PR
            {
                super(800L);
            }

            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                NovelCollectListFragment novelCollectListFragment = this.a;
                MusicProviderConfig.LIZ.getClass();
                novelCollectListFragment.YV((Context) MusicProviderConfig.LJ.getValue());
            }
        };
        TextTitleBar textTitleBar7 = this.B;
        if (textTitleBar7 != null && (endText = textTitleBar7.getEndText()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(endText, debounceOnClickListener);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        XV(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        if (this.w) {
            NormalTitleBar normalTitleBar3 = this.A;
            if (normalTitleBar3 != null) {
                normalTitleBar3.setVisibility(8);
            }
            TextTitleBar textTitleBar8 = this.B;
            if (textTitleBar8 != null) {
                textTitleBar8.setVisibility(8);
            }
            FragmentActivity activity3 = getActivity();
            if (activity3 != null && (viewFindViewById = activity3.findViewById(R.id._0n__res_0x7f0aada2)) != null) {
                viewFindViewById.setVisibility(8);
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
