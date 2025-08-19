package com.ss.android.ugc.aweme.choosemusic.fragment;

import X.AbstractC1344640kzD;
import X.AbstractC1344790kzS;
import X.C1344710kzK;
import X.C1344750kzO;
import X.C1DMC;
import X.C1DMF;
import X.C1DMK;
import X.C1DO0;
import X.C1DOG;
import X.C1DOR;
import X.C1DOU;
import X.C2258881DMt;
import X.C2259071DNm;
import X.C287520B8p;
import X.C288120BAx;
import X.C532600Knv;
import X.C680410Qfk;
import X.InterfaceC2258731DMe;
import X.InterfaceC2258911DMw;
import X.InterfaceC2259321DOl;
import Y.ACListenerS57S0100000_20;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.router.SmartRouter;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.choosemusic.model.SearchSugEntity;
import com.ss.android.ugc.aweme.discover.model.Banner;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.music.choosemusic.history.MusicSearchHistory;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.uipack.adapter.ChooseMusicRapidAdapter;
import com.ss.android.ugc.aweme.music.uipack.adapter.bean.TabBean;
import com.ss.android.ugc.aweme.music.uipack.adapter.viewholder.ChooseMusicGeneralViewHolder;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes44.dex */
public class SearchMusicFragment extends Fragment implements InterfaceC2258731DMe, SceneInterface {
    public RecyclerView d;
    public InterfaceC2258911DMw e;
    public boolean g;
    public boolean h;
    public boolean j;

    /* renamed from: m, reason: collision with root package name */
    public int f8902m;
    public int n;
    public int p;

    /* renamed from: t, reason: collision with root package name */
    public EditText f8903t;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new Function0<DmtStatusView>() { // from class: com.ss.android.ugc.aweme.choosemusic.fragment.SearchMusicFragment$mDmtStatusView$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ DmtStatusView invoke() {
            DmtDefaultView dmtDefaultView;
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
            View view = this.this$0.getView();
            Intrinsics.checkNotNull(view);
            DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(this.this$0.getContext());
            builderCreateDefaultBuilder.LIZLLL(R.string.__res_0x7f11b495, new ACListenerS57S0100000_20(this.this$0, 69));
            final SearchMusicFragment searchMusicFragment = this.this$0;
            searchMusicFragment.getClass();
            final String strLJIIIZ = IMusicExternalServiceKt.LIZ().LJIIIZ().LJIIIZ();
            if (!TextUtils.isEmpty(strLJIIIZ)) {
                Context context = searchMusicFragment.getContext();
                Intrinsics.checkNotNull(context);
                SpannableString spannableString = new SpannableString(context.getString(R.string.__res_0x7f117937));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.1Ccu
                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public final void updateDrawState(TextPaint ds) {
                        Intrinsics.checkNotNullParameter(ds, "ds");
                        super.updateDrawState(ds);
                        ds.setUnderlineText(false);
                    }

                    @Override // android.text.style.ClickableSpan
                    public final void onClick(View textView) {
                        String imprId;
                        Intrinsics.checkNotNullParameter(textView, "textView");
                        String str = strLJIIIZ;
                        Intrinsics.checkNotNull(str);
                        C029F c029fLIZ = C029G.LIZ(str);
                        c029fLIZ.LIZ("enter_from", "video_shoot_page");
                        c029fLIZ.LIZ("search_keyword", searchMusicFragment.xV().o.LIZ);
                        LogPbBean logPbBean = searchMusicFragment.xV().o.LIZJ;
                        if (logPbBean == null || (imprId = logPbBean.getImprId()) == null) {
                            imprId = "";
                        }
                        c029fLIZ.LIZ("search_id", imprId);
                        SmartRouter.buildRoute(searchMusicFragment.getContext(), c029fLIZ.LIZIZ().toString()).open();
                    }
                }, 8, spannableString.length(), 33);
                Context context2 = searchMusicFragment.getContext();
                Intrinsics.checkNotNull(context2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f0616e6)), 8, spannableString.length(), 33);
                if (searchMusicFragment.h) {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80ffffff");
                } else {
                    Context context3 = searchMusicFragment.getContext();
                    Intrinsics.checkNotNull(context3);
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context3, R.color.__res_0x7f060e8c);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2), 0, 9, 33);
                dmtDefaultView = new DmtDefaultView(searchMusicFragment.getContext(), null);
                DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(searchMusicFragment.getContext());
                builder.title(R.string.__res_0x7f11b499);
                builder.LIZ.LJIILLIIL = true;
                builder.LIZIZ(spannableString);
                dmtDefaultView.setStatus(builder.build());
            } else {
                Context context4 = searchMusicFragment.getContext();
                Intrinsics.checkNotNull(context4);
                String string = context4.getString(R.string.__res_0x7f1120da);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                SpannableString spannableString2 = new SpannableString(string);
                Context context5 = searchMusicFragment.getContext();
                Intrinsics.checkNotNull(context5);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString2, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context5, R.color.__res_0x7f0616f2)), 0, spannableString2.length(), 33);
                dmtDefaultView = new DmtDefaultView(searchMusicFragment.getContext(), null);
                DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(searchMusicFragment.getContext());
                builder2.title(R.string.__res_0x7f11b499);
                Context context6 = searchMusicFragment.getContext();
                Intrinsics.checkNotNull(context6);
                builder2.LIZJ(context6.getString(R.string.__res_0x7f1160bb));
                dmtDefaultView.setStatus(builder2.build());
            }
            builderCreateDefaultBuilder.setEmptyView(dmtDefaultView);
            builderCreateDefaultBuilder.setColorMode(this.this$0.h ? 1 : 0);
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
            if (this.this$0.h) {
                dmtStatusView.setForceDarkTheme(Boolean.TRUE);
                return dmtStatusView;
            }
            dmtStatusView.setForceLightTheme(Boolean.TRUE);
            return dmtStatusView;
        }
    });
    public ChooseMusicGeneralViewHolder.StyleConfig f = new ChooseMusicGeneralViewHolder.StyleConfig();
    public boolean k = true;
    public String l = "";
    public String o = "";
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 63));
    public final AbstractC1344790kzS r = C1344710kzK.LIZIZ.LIZIZ(this, new AbstractC1344640kzD() { // from class: X.0kzd
        @Override // X.AbstractC1344640kzD
        public final void LIZ() {
            this.LIZ.zV().qU();
        }
    });
    public final Lazy s = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 62));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/choosemusic/fragment/SearchMusicFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SearchMusicFragment";
    }

    @Override // X.InterfaceC2258711DMc
    public final void onExit() {
    }

    @Override // X.InterfaceC2258711DMc
    public final void tz() {
    }

    @Override // X.InterfaceC2258711DMc
    public final void yJ() {
    }

    public class AdapterListener implements InterfaceC2259321DOl {
        public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(69));

        @Override // X.InterfaceC2259321DOl
        public final void F2() {
        }

        @Override // X.C1DP6
        public final void Kh() {
        }

        @Override // X.InterfaceC2259361DOp
        public final void Oc() {
        }

        @Override // X.InterfaceC2259321DOl
        public final void UC() {
        }

        @Override // X.InterfaceC2259311DOk
        public final void eP() {
        }

        @Override // X.InterfaceC2259311DOk
        public final boolean enableLocalAudio() {
            return true;
        }

        @Override // X.InterfaceC2259361DOp
        public final void DK() {
            SearchMusicFragment.this.getClass();
        }

        @Override // X.InterfaceC2259321DOl
        public final void dismissKeyBoard() {
            SearchMusicFragment.this.getClass();
        }

        @Override // X.InterfaceC2259211DOa
        public final ChooseMusicGeneralViewHolder.StyleConfig j() {
            return SearchMusicFragment.this.f;
        }

        @Override // X.InterfaceC2259321DOl
        public final void A(TabBean.TabItem index) {
            Intrinsics.checkNotNullParameter(index, "index");
        }

        @Override // X.InterfaceC2259211DOa
        public final int Hy(MusicBuzModel buzModel) {
            Intrinsics.checkNotNullParameter(buzModel, "buzModel");
            return -1;
        }

        @Override // X.InterfaceC2259361DOp
        public final void aV(C1DMK sugWord) {
            Intrinsics.checkNotNullParameter(sugWord, "sugWord");
        }

        @Override // X.InterfaceC2259321DOl
        public final void f3(boolean z) {
            SearchMusicFragment.this.getClass();
        }

        @Override // X.InterfaceC2259361DOp
        public final void nO(C1DMK sugWord) {
            Intrinsics.checkNotNullParameter(sugWord, "sugWord");
        }

        @Override // X.InterfaceC2259211DOa
        public final boolean LJJLIIIJLLLLLLLZ(MusicBuzModel buzModel) {
            Intrinsics.checkNotNullParameter(buzModel, "buzModel");
            return SearchMusicFragment.this.zV().LJJLIIIJLLLLLLLZ(buzModel);
        }

        public AdapterListener() {
        }

        @Override // X.InterfaceC2259361DOp
        public final void Tj(String keyword) {
            Intrinsics.checkNotNullParameter(keyword, "keyword");
            SearchMusicFragment searchMusicFragment = SearchMusicFragment.this;
            searchMusicFragment.getClass();
            EditText editText = searchMusicFragment.f8903t;
            EditText editText2 = null;
            if (editText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editText");
                editText = null;
            }
            editText.setText(keyword);
            EditText editText3 = SearchMusicFragment.this.f8903t;
            if (editText3 != null) {
                editText2 = editText3;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("editText");
            }
            editText2.setSelection(keyword.length());
            C1DMF c1dmf = SearchMusicFragment.this.xV().o;
            c1dmf.getClass();
            c1dmf.LIZ = keyword;
            SearchMusicFragment.this.xV().o.LJI = false;
            SearchMusicFragment.this.xV().gl1(keyword, "correct");
        }

        @Override // X.InterfaceC2259311DOk
        public final void YK(C532600Knv c532600Knv, C1DOR c1dor) {
            C2258881DMt.LJIIZILJ(c532600Knv, c1dor);
        }

        @Override // X.InterfaceC2259311DOk
        public final void ZT(C532600Knv c532600Knv, C1DOR c1dor) {
            C2258881DMt.LJIJI(c532600Knv, c1dor);
        }

        @Override // X.InterfaceC2259311DOk
        public final void jn(C532600Knv c532600Knv, C1DOR c1dor) {
            C2258881DMt.LJIILL(c532600Knv, c1dor);
        }

        @Override // X.InterfaceC2259361DOp
        public final void ml(MusicSearchHistory musicSearchHistory, C288120BAx c288120BAx) {
            C2258881DMt.LJIL(musicSearchHistory, c288120BAx);
        }

        @Override // X.InterfaceC2259311DOk
        public final void mx(C532600Knv c532600Knv, C1DOR c1dor) {
            C2258881DMt.LJIILJJIL(c532600Knv, c1dor);
        }

        @Override // X.InterfaceC2259251DOe
        public final void pP(C1DOG c1dog, C1DOU c1dou) {
            C2258881DMt.LIZJ(c1dog, c1dou);
        }

        @Override // X.C1DP6
        public final void pj(C2259071DNm c2259071DNm, String str) {
            C2258881DMt.LJIIIZ(c2259071DNm, str);
        }

        @Override // X.InterfaceC2259311DOk
        public final void wE(C532600Knv c532600Knv, C1DOR c1dor) {
            C2258881DMt.LJIJ(c532600Knv, c1dor);
        }

        @Override // X.InterfaceC2259311DOk
        public final void x7(C532600Knv c532600Knv, C1DOR c1dor) {
            C2258881DMt.LJIILLIIL(c532600Knv, c1dor);
        }

        @Override // X.InterfaceC2259361DOp
        public final void Ag(SearchSugEntity searchSug, C287520B8p viewHolder) {
            Intrinsics.checkNotNullParameter(searchSug, "searchSug");
            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            SearchMusicFragment.this.getClass();
        }

        @Override // X.InterfaceC2259361DOp
        public final void Dy(MusicSearchHistory history, C288120BAx viewHolder) {
            Intrinsics.checkNotNullParameter(history, "history");
            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            SearchMusicFragment.this.getClass();
        }

        @Override // X.InterfaceC2259361DOp
        public final void mA(SearchSugEntity searchSug, C287520B8p viewHolder) {
            Intrinsics.checkNotNullParameter(searchSug, "searchSug");
            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            SearchMusicFragment.this.getClass();
        }

        @Override // X.InterfaceC2259361DOp
        public final void uv(MusicSearchHistory history, C288120BAx viewHolder) {
            Intrinsics.checkNotNullParameter(history, "history");
            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            SearchMusicFragment.this.getClass();
        }

        @Override // X.InterfaceC2259211DOa
        public final void C(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder viewHolder) {
            Intrinsics.checkNotNullParameter(buzModel, "buzModel");
            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            SearchMusicFragment.this.zV().C(buzModel, viewHolder);
        }

        @Override // X.InterfaceC2259211DOa
        public final void H0(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder viewHolder) {
            Intrinsics.checkNotNullParameter(buzModel, "buzModel");
            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            SearchMusicFragment.this.zV().H0(buzModel, viewHolder);
        }

        @Override // X.InterfaceC2259211DOa
        public final void LLLLIILLL(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder viewHolder) {
            Intrinsics.checkNotNullParameter(buzModel, "buzModel");
            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            SearchMusicFragment.this.zV().LLLLIILLL(buzModel, viewHolder);
        }

        @Override // X.InterfaceC2259211DOa
        public final void V(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder viewHolder) {
            Intrinsics.checkNotNullParameter(buzModel, "buzModel");
            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            AbstractC1344790kzS abstractC1344790kzS = SearchMusicFragment.this.r;
            if (abstractC1344790kzS != null) {
                abstractC1344790kzS.LJIILL(1, 2);
            }
            SearchMusicFragment.this.zV().V(buzModel, viewHolder);
        }

        @Override // X.InterfaceC2259251DOe
        public final void E9(MusicBuzModel musicBuzModel, C1DOG c1dog, C1DOU c1dou) {
            C2258881DMt.LJFF(musicBuzModel, c1dog, c1dou);
        }

        @Override // X.InterfaceC2259321DOl
        public final void O5(C1DO0 c1do0, Banner banner, int i) {
            C2258881DMt.LIZ(c1do0, banner);
        }

        @Override // X.InterfaceC2259321DOl
        public final void vt(C1DO0 c1do0, Banner banner, int i) {
            C2258881DMt.LIZIZ(c1do0, banner);
        }

        @Override // X.InterfaceC2259211DOa
        public final void n0(MusicBuzModel buzModel, int i, int i2) {
            Intrinsics.checkNotNullParameter(buzModel, "buzModel");
            SearchMusicFragment.this.zV().n0(buzModel, i, i2);
        }

        @Override // X.InterfaceC2259211DOa
        public final void yx(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolder, C1344750kzO c1344750kzO) {
            Intrinsics.checkNotNullParameter(buzModel, "buzModel");
            SearchMusicFragment.this.zV().IA(buzModel, c1344750kzO, SearchMusicFragment.this.xV().o.LIZLLL);
        }

        @Override // X.InterfaceC2259211DOa
        public final void sU(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolder, Integer num) {
            Intrinsics.checkNotNullParameter(buzModel, "buzModel");
            SearchMusicFragment.this.zV().PE(buzModel, num, SearchMusicFragment.this.xV().o.LIZJ, SearchMusicFragment.this.xV().o.LIZLLL);
        }

        @Override // X.InterfaceC2259251DOe
        public final void Pb(MusicBuzModel musicBuzModel, ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolder, C1DOG c1dog, C1DOU c1dou) {
            C2258881DMt.LJ(musicBuzModel, chooseMusicGeneralViewHolder, c1dog, c1dou);
        }

        @Override // X.InterfaceC2259251DOe
        public final void Rr(MusicBuzModel musicBuzModel, ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolder, C1DOG c1dog, C1DOU c1dou) {
            C2258881DMt.LJIIIIZZ(musicBuzModel, chooseMusicGeneralViewHolder, c1dog, c1dou);
        }

        @Override // X.InterfaceC2259251DOe
        public final void Y5(MusicBuzModel musicBuzModel, ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolder, C1DOG c1dog, C1DOU c1dou) {
            C2258881DMt.LIZLLL(musicBuzModel, chooseMusicGeneralViewHolder, c1dog, c1dou);
        }

        @Override // X.InterfaceC2259251DOe
        public final void ab(MusicBuzModel musicBuzModel, ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolder, C1DOG c1dog, C1DOU c1dou) {
            C2258881DMt.LJI(musicBuzModel, chooseMusicGeneralViewHolder, c1dog, c1dou);
        }

        @Override // X.InterfaceC2259251DOe
        public final void ua(MusicBuzModel musicBuzModel, ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolder, C1DOG c1dog, C1DOU c1dou) {
            C2258881DMt.LJII(musicBuzModel, c1dog, c1dou);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        AbstractC1344790kzS abstractC1344790kzS = this.r;
        if (abstractC1344790kzS != null) {
            abstractC1344790kzS.LJIIL();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        AbstractC1344790kzS abstractC1344790kzS = this.r;
        if (abstractC1344790kzS != null) {
            abstractC1344790kzS.LJIIJ();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        AbstractC1344790kzS abstractC1344790kzS = this.r;
        if (abstractC1344790kzS != null) {
            abstractC1344790kzS.LJIIJJI();
        }
    }

    public final ChooseMusicRapidAdapter uV() {
        return (ChooseMusicRapidAdapter) this.s.getValue();
    }

    public final RecyclerView vV() {
        RecyclerView recyclerView = this.d;
        if (recyclerView != null) {
            return recyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contentRecyclerView");
        return null;
    }

    public final DmtStatusView wV() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtStatusView) value;
    }

    public final SearchMusicDataModel xV() {
        return (SearchMusicDataModel) this.q.getValue();
    }

    public final InterfaceC2258911DMw zV() {
        InterfaceC2258911DMw interfaceC2258911DMw = this.e;
        if (interfaceC2258911DMw != null) {
            return interfaceC2258911DMw;
        }
        Intrinsics.throwUninitializedPropertyAccessException("searchHost");
        return null;
    }

    @Override // X.InterfaceC2258711DMc
    public final void DR() {
        View view = getView();
        if (view != null) {
            view.setVisibility(8);
        }
        zV().aU(0);
    }

    @Override // X.InterfaceC2258711DMc
    public final void onCancel() {
        View view = getView();
        if (view != null) {
            view.setVisibility(8);
        }
        C1344710kzK.LIZIZ.LIZLLL();
        zV().qU();
        xV().al1();
        zV().aU(8);
    }

    @Override // X.InterfaceC2258711DMc
    public final void onClear() {
        View view = getView();
        if (view != null) {
            view.setVisibility(8);
        }
        AbstractC1344790kzS abstractC1344790kzS = this.r;
        if (abstractC1344790kzS != null) {
            abstractC1344790kzS.LJIILL(1, 1);
        }
        zV().qU();
        xV().al1();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        AbstractC1344790kzS abstractC1344790kzS = this.r;
        if (abstractC1344790kzS != null) {
            abstractC1344790kzS.LJIIIZ();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        Bundle arguments = getArguments();
        if (arguments != null) {
            if (arguments.getSerializable("general_style") instanceof ChooseMusicGeneralViewHolder.StyleConfig) {
                Serializable serializable = arguments.getSerializable("general_style");
                Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.ss.android.ugc.aweme.music.uipack.adapter.viewholder.ChooseMusicGeneralViewHolder.StyleConfig");
                this.f = (ChooseMusicGeneralViewHolder.StyleConfig) serializable;
            }
            arguments.getBoolean("open_search_sug", true);
            this.g = arguments.getBoolean("open_search_video", false);
            this.h = arguments.getBoolean("dark_mode", false);
            arguments.getInt("cut_limit", 0);
            this.j = arguments.getBoolean("lyric_api", false);
            this.k = arguments.getBoolean("open_correct", true);
            String string = arguments.getString("shoot_type", "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.l = string;
            this.n = arguments.getInt("time_tab_type", 0);
            String string2 = arguments.getString("snapshot_type", "");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            this.o = string2;
            this.p = arguments.getInt("photograph_album_type", 0);
            this.f8902m = arguments.getInt("shoot_duration", 0);
            if (Intrinsics.areEqual(this.o, "word") || Intrinsics.areEqual(this.o, UGCMonitor.TYPE_PHOTO)) {
                this.f8902m = 0;
            }
        }
    }

    @Override // X.InterfaceC2258711DMc
    public final void D5(String text, String searchType) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(searchType, "searchType");
        View view = getView();
        if (view != null) {
            view.setVisibility(0);
        }
        C1DMF c1dmf = xV().o;
        c1dmf.getClass();
        c1dmf.LIZ = text;
        xV().bl1();
        xV().al1();
        if (text.length() > 0 && StringsKt__StringsKt.trim((CharSequence) text).toString().length() > 0) {
            vV().scrollToPosition(0);
            xV().o.LJI = true;
            xV().gl1(StringsKt__StringsKt.trim((CharSequence) text).toString(), searchType);
            KeyboardUtils.dismissKeyboard(getView());
        }
        Context context = getContext();
        if (context != null) {
            C1344710kzK.LIZIZ.LIZ(context);
        }
    }

    @Override // X.InterfaceC2258731DMe
    public final void kz(EditText editText, ImageView clearImageView, DuxTextView cancelTextView) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        Intrinsics.checkNotNullParameter(clearImageView, "clearImageView");
        Intrinsics.checkNotNullParameter(cancelTextView, "cancelTextView");
        this.f8903t = editText;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        FragmentManager supportFragmentManager;
        FragmentTransaction fragmentTransactionBeginTransaction;
        AbstractC1344790kzS abstractC1344790kzS;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View root = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d12b9, viewGroup, false);
        Intrinsics.checkNotNull(root);
        Intrinsics.checkNotNullParameter(root, "root");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.wm2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(recyclerView, "<set-?>");
        this.d = recyclerView;
        vV().setLayoutManager(new WrapLinearLayoutManager(getContext(), 1));
        vV().setAdapter(uV());
        vV().addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0QTj
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, int i, RecyclerView parent) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(parent, "parent");
            }
        });
        if (getActivity() instanceof C1DMC) {
            KeyEventDispatcher.Component activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.ss.android.ugc.aweme.choosemusic.fragment.SearchHostContainer");
            InterfaceC2258911DMw interfaceC2258911DMwLLLLLJIL = ((C1DMC) activity).LLLLLJIL();
            Intrinsics.checkNotNullParameter(interfaceC2258911DMwLLLLLJIL, "<set-?>");
            this.e = interfaceC2258911DMwLLLLLJIL;
            zV().gl(this);
        } else {
            Scene sceneLIZ = null;
            if (viewGroup != null) {
                sceneLIZ = C680410Qfk.LIZ(viewGroup);
            }
            if (sceneLIZ instanceof C1DMC) {
                Intrinsics.checkNotNullParameter(viewGroup, "<this>");
                LifecycleOwner lifecycleOwnerLIZ = C680410Qfk.LIZ(viewGroup);
                Intrinsics.checkNotNull(lifecycleOwnerLIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.choosemusic.fragment.SearchHostContainer");
                InterfaceC2258911DMw interfaceC2258911DMwLLLLLJIL2 = ((C1DMC) lifecycleOwnerLIZ).LLLLLJIL();
                Intrinsics.checkNotNullParameter(interfaceC2258911DMwLLLLLJIL2, "<set-?>");
                this.e = interfaceC2258911DMwLLLLLJIL2;
                zV().gl(this);
            } else {
                FragmentActivity activity2 = getActivity();
                if (activity2 != null && (supportFragmentManager = activity2.getSupportFragmentManager()) != null && (fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction()) != null) {
                    Fragment fragmentFindFragmentById = supportFragmentManager.findFragmentById(R.id.ixt);
                    if (fragmentFindFragmentById != null) {
                        fragmentTransactionBeginTransaction.remove(fragmentFindFragmentById);
                    }
                    Fragment fragmentFindFragmentById2 = supportFragmentManager.findFragmentById(R.id.hkp);
                    if (fragmentFindFragmentById2 != null) {
                        fragmentTransactionBeginTransaction.remove(fragmentFindFragmentById2);
                    }
                    fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                }
            }
        }
        if ((viewGroup instanceof FrameLayout) && (abstractC1344790kzS = this.r) != null) {
            abstractC1344790kzS.LJJIIJZLJL((FrameLayout) viewGroup);
        }
        return root;
    }
}
