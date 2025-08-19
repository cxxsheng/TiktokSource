package com.ss.android.ugc.aweme.search.music;

import X.AbstractC1331840keZ;
import X.C0Z53;
import X.C0ZG6;
import X.C0ZG8;
import X.C0ZGF;
import X.C0ZGN;
import X.C1196550h8M;
import X.C1DMX;
import X.C1DNK;
import X.C515160K2d;
import X.C876030YIc;
import X.C885570Yhs;
import X.C885600Yhv;
import X.C890170YpI;
import X.C893000Ytr;
import X.C893280YuJ;
import X.C893480Yud;
import X.C893510Yug;
import X.C894520YwJ;
import X.InterfaceC1512505pI;
import Y.ACListenerS57S0100000_20;
import Y.AConsumerS108S0100000_21;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.router.SmartRouter;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.model.QueryCorrectInfo;
import com.ss.android.ugc.aweme.discover.model.SearchBullet;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.dynamic.business.config.TabDynamicDocumentFactory;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.music.SearchChooseMusicExtraInfo;
import com.ss.android.ugc.aweme.search.music.SearchChooseMusicModel;
import com.ss.android.ugc.aweme.search.music.SearchChooseMusicViewHandler;
import com.ss.android.ugc.aweme.search.music.choose.bullet.SearchMusicBulletPlayerHelper;
import com.ss.android.ugc.aweme.search.utils.FeelGoodEntranceParams;
import com.ss.android.ugc.aweme.search.utils.ISearchFeelGoodUtils;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes15.dex */
public final class SearchChooseMusicFragment extends Fragment implements C1DNK, InterfaceC1512505pI, C0Z53, SceneInterface {
    public static final /* synthetic */ int p = 0;
    public final C885600Yhv c = new C885600Yhv(this);
    public final SearchChooseMusicModel d;
    public C890170YpI e;
    public RecyclerView f;
    public FrameLayout g;
    public DmtStatusView h;
    public SearchChooseMusicExtraInfo j;
    public C0ZGF k;
    public C0ZG6 l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f12143m;
    public boolean n;
    public C893510Yug o;

    @Override // X.C0Z53
    public final String cx() {
        return "search_video_music";
    }

    @Override // X.C1DNK
    public final Fragment getFragment() {
        return this;
    }

    @Override // X.C0Z53
    public final LifecycleOwner getLifecycleOwner() {
        return this;
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/music/SearchChooseMusicFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SearchChooseMusicFragment";
    }

    @Override // X.C1DNK
    public final void onHide() {
        this.c.LJ(false);
    }

    @Override // X.C0Z53
    public final void lt() {
        C1196550h8M c1196550h8M = C1196550h8M.a;
        c1196550h8M.LJFF(this, true);
        FrameLayout frameLayout = this.g;
        if (frameLayout != null) {
            ISearchFeelGoodUtils.DefaultImpls.removeFeelGoodEntrance$default(c1196550h8M, frameLayout, null, 2, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        this.c.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C885600Yhv c885600Yhv = this.c;
        c885600Yhv.LIZIZ();
        c885600Yhv.f.LJFF(false);
        C0ZGN.LIZIZ();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        this.c.onResume();
        if (C894520YwJ.LJ("music_create")) {
            C876030YIc.LJ = hashCode();
        }
    }

    public SearchChooseMusicFragment() {
        SearchChooseMusicModel searchChooseMusicModel = new SearchChooseMusicModel();
        searchChooseMusicModel.bl1().observe(this, new C515160K2d(new ALambdaS905S0100000_21(this, 196)));
        ((LiveData) searchChooseMusicModel.g.getValue()).observe(this, new C515160K2d(new ALambdaS905S0100000_21(this, 197)));
        searchChooseMusicModel.cl1().observe(this, new C515160K2d(new ALambdaS905S0100000_21(this, 198)));
        this.d = searchChooseMusicModel;
        this.f12143m = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 986));
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        SearchChooseMusicModel searchChooseMusicModel = this.d;
        C0ZG8 c0zg8 = searchChooseMusicModel.e;
        if (!c0zg8.LJFF && c0zg8.LJI) {
            c0zg8.LJFF = true;
            ((LiveData) searchChooseMusicModel.g.getValue()).setValue(1);
            searchChooseMusicModel.c = searchChooseMusicModel.Yk1(false).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS108S0100000_21(new ALambdaS905S0100000_21(searchChooseMusicModel, 199), 14), new AConsumerS108S0100000_21(new ALambdaS905S0100000_21(searchChooseMusicModel, CameraPositionSearchWaitTime.DEFAULT), 14));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // X.C1DNK
    public final void L4(C1DMX callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.l = callback;
    }

    @Override // X.C1DNK
    public final void tL(C0ZGF callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.k = callback;
    }

    @Override // X.C0Z53
    public final void K5(FeelGoodEntranceParams params) {
        FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(params, "params");
        if (getActivity() != null && (frameLayout = this.g) != null) {
            ISearchFeelGoodUtils.DefaultImpls.showFeelGoodView$default(C1196550h8M.a, this, frameLayout, params, null, null, 24, null);
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        C893510Yug c893510Yug;
        FrameLayout frameLayout;
        super.setUserVisibleHint(z);
        if (!z && (frameLayout = this.g) != null) {
            ISearchFeelGoodUtils.DefaultImpls.hideFeelGoodTips$default(C1196550h8M.a, frameLayout, null, 2, null);
        }
        if (this.n != z && (c893510Yug = this.o) != null) {
            c893510Yug.bl1(new C893000Ytr("video_music", z), "search_fragment_status");
        }
        this.n = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [X.0YpI, X.0kiK, androidx.recyclerview.widget.RecyclerView$Adapter] */
    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        SearchChooseMusicExtraInfo searchChooseMusicExtraInfo;
        int i;
        Context context;
        DmtDefaultView dmtDefaultView;
        int i2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.o = C893480Yud.LIZ(activity);
        }
        Bundle arguments = getArguments();
        DynamicDocument dynamicDocumentLIZ = null;
        if (arguments != null) {
            searchChooseMusicExtraInfo = (SearchChooseMusicExtraInfo) arguments.getParcelable("music_extra_info");
        } else {
            searchChooseMusicExtraInfo = null;
        }
        this.j = searchChooseMusicExtraInfo;
        C885600Yhv c885600Yhv = this.c;
        c885600Yhv.b = this;
        c885600Yhv.g = searchChooseMusicExtraInfo;
        c885600Yhv.LIZJ(c885600Yhv.f);
        SearchChooseMusicModel searchChooseMusicModel = this.d;
        searchChooseMusicModel.a = this.j;
        searchChooseMusicModel.d = this;
        SearchMusicBulletPlayerHelper searchMusicBulletPlayerHelper = (SearchMusicBulletPlayerHelper) this.f12143m.getValue();
        if (searchMusicBulletPlayerHelper != null) {
            searchMusicBulletPlayerHelper.h = this.d;
        }
        this.f = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dj2);
        this.g = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lwo);
        this.h = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
        final Context context2 = view.getContext();
        SearchChooseMusicExtraInfo searchChooseMusicExtraInfo2 = this.j;
        if (searchChooseMusicExtraInfo2 != null && searchChooseMusicExtraInfo2.o) {
            i = 1;
        } else {
            i = 0;
        }
        DmtStatusView dmtStatusView = this.h;
        if (dmtStatusView != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context2);
            builderCreateDefaultBuilder.LIZLLL(R.string.__res_0x7f11b495, new ACListenerS57S0100000_20(this, 157));
            Intrinsics.checkNotNull(context2);
            final String strLJIIIZ = IMusicExternalServiceKt.LIZ().LJIIIZ().LJIIIZ();
            if (strLJIIIZ != null && strLJIIIZ.length() > 0) {
                SpannableString spannableString = new SpannableString(context2.getString(R.string.__res_0x7f117937));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.0Z0N
                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public final void updateDrawState(TextPaint ds) {
                        Intrinsics.checkNotNullParameter(ds, "ds");
                        super.updateDrawState(ds);
                        ds.setUnderlineText(false);
                    }

                    @Override // android.text.style.ClickableSpan
                    public final void onClick(View textView) {
                        Intrinsics.checkNotNullParameter(textView, "textView");
                        C029F c029fLIZ = C029G.LIZ(strLJIIIZ);
                        c029fLIZ.LIZ("enter_from", "video_shoot_page");
                        c029fLIZ.LIZ("search_keyword", this.d.e.LIZ);
                        String str = this.d.e.LJ;
                        if (str == null) {
                            str = "";
                        }
                        c029fLIZ.LIZ("search_id", str);
                        SmartRouter.buildRoute(context2, c029fLIZ.LIZIZ().toString()).open();
                    }
                }, 8, spannableString.length(), 33);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f0616e6)), 8, spannableString.length(), 33);
                if (i != 0) {
                    i2 = R.color.ConstTextInverse;
                } else {
                    i2 = R.color.__res_0x7f060e8c;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, i2)), 0, 9, 33);
                dmtDefaultView = new DmtDefaultView(context2, null);
                DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(context2);
                builder.title(R.string.__res_0x7f11b499);
                builder.LIZ.LJIILLIIL = true;
                builder.LIZIZ(spannableString);
                dmtDefaultView.setStatus(builder.build());
            } else {
                String string = context2.getString(R.string.__res_0x7f1120da);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                SpannableString spannableString2 = new SpannableString(string);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString2, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f0616f2)), 0, spannableString2.length(), 33);
                dmtDefaultView = new DmtDefaultView(context2, null);
                DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(context2);
                builder2.title(R.string.__res_0x7f11b499);
                builder2.LIZJ(context2.getString(R.string.__res_0x7f1160bb));
                dmtDefaultView.setStatus(builder2.build());
            }
            builderCreateDefaultBuilder.setEmptyView(dmtDefaultView);
            builderCreateDefaultBuilder.setColorMode(i);
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
            if (i != 0) {
                dmtStatusView.setForceDarkTheme(Boolean.TRUE);
            } else {
                dmtStatusView.setForceLightTheme(Boolean.TRUE);
            }
        }
        final RecyclerView recyclerView = this.f;
        if (recyclerView != 0) {
            final SearchChooseMusicModel searchChooseMusicModel2 = this.d;
            final C885600Yhv c885600Yhv2 = this.c;
            final ALambdaS852S0100000_21 aLambdaS852S0100000_21 = new ALambdaS852S0100000_21(this, 987);
            ?? r5 = new AbstractC1331840keZ<Object>(recyclerView, searchChooseMusicModel2, c885600Yhv2, aLambdaS852S0100000_21) { // from class: X.0YpI
                public final RecyclerView B;
                public final SearchChooseMusicModel C;
                public final C885600Yhv D;
                public final Function0<Unit> E;
                public final SearchChooseMusicViewHandler F;
                public int G;

                @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
                public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    super.onViewAttachedToWindow(holder);
                    this.D.LJFF(holder);
                }

                @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
                public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    super.onViewDetachedFromWindow(holder);
                    this.D.LJI(holder);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final void onViewRecycled(RecyclerView.ViewHolder holder) throws JSONException {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    super.onViewRecycled(holder);
                    if (holder instanceof C889980Yoz) {
                        ((C889980Yoz) holder).onViewRecycled();
                    } else {
                        if (!(holder instanceof C893560Yul)) {
                            return;
                        }
                        ((C893560Yul) holder).onViewRecycled();
                    }
                }

                @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
                public final void setData(List<Object> list) {
                    super.setData(list);
                    this.G = Integer.MIN_VALUE;
                    C781720Uel c781720Uel = this.F.LJIIIZ;
                    c781720Uel.LIZLLL.clear();
                    c781720Uel.LIZJ.clear();
                }

                @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
                public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup viewGroup) {
                    DmtStatusView dmtStatusView2;
                    RecyclerView.ViewHolder viewHolderOnCreateFooterViewHolder = super.onCreateFooterViewHolder(viewGroup);
                    View view2 = viewHolderOnCreateFooterViewHolder.itemView;
                    if ((view2 instanceof DmtStatusView) && (dmtStatusView2 = (DmtStatusView) view2) != null) {
                        DmtStatusView.Builder builderNewBuilder = dmtStatusView2.newBuilder();
                        builderNewBuilder.setEmptyView(new View(dmtStatusView2.getContext()));
                        dmtStatusView2.setBuilder(builderNewBuilder);
                    }
                    Intrinsics.checkNotNull(viewHolderOnCreateFooterViewHolder);
                    return viewHolderOnCreateFooterViewHolder;
                }

                @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
                public final int getBasicItemViewType(int i3) {
                    String schema;
                    Object obj = this.mItems.get(i3);
                    if (obj == null) {
                        return super.getBasicItemViewType(i3);
                    }
                    if (obj instanceof QueryCorrectInfo) {
                        return MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE;
                    }
                    if (obj instanceof MusicModel) {
                        MusicModel musicModel = (MusicModel) obj;
                        int cardType = musicModel.getCardType();
                        if (cardType != 1) {
                            if (cardType != 998) {
                                if (cardType != 999) {
                                    return musicModel.getCardType();
                                }
                                SearchChooseMusicViewHandler searchChooseMusicViewHandler = this.D.f;
                                searchChooseMusicViewHandler.getClass();
                                C781720Uel c781720Uel = searchChooseMusicViewHandler.LJIIIZ;
                                DynamicPatch dynamicPatch = musicModel.getDynamicPatch();
                                if (dynamicPatch == null || (schema = dynamicPatch.getSchema()) == null) {
                                    schema = "";
                                }
                                return c781720Uel.LIZ(i3, schema) + 999;
                            }
                            return 769;
                        }
                        return CameraPositionConfigMaxFrameSize.DEFAULT;
                    }
                    return -1;
                }

                @Override // X.AbstractC1331840keZ
                public final RecyclerView.ViewHolder LLLLZLLIL(int i3, ViewGroup viewGroup) {
                    RecyclerView.ViewHolder viewHolder = null;
                    if (viewGroup == null) {
                        Intrinsics.checkNotNullExpressionValue(null, "onCreateItemViewHolder(...)");
                        return null;
                    }
                    if (i3 >= 999) {
                        SearchChooseMusicViewHandler searchChooseMusicViewHandler = this.F;
                        RecyclerView recyclerView2 = this.B;
                        searchChooseMusicViewHandler.getClass();
                        Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                        DynamicDocument dynamicDocument = searchChooseMusicViewHandler.LJIIL;
                        if (dynamicDocument != null) {
                            Intrinsics.checkNotNull(dynamicDocument);
                            C893560Yul c893560YulLIZ = dynamicDocument.i.LIZ();
                            Intrinsics.checkNotNull(c893560YulLIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.dynamic.business.vh.GenericDynamicCard");
                            return c893560YulLIZ;
                        }
                        int i4 = C889980Yoz.s;
                        return C889990Yp0.LIZ(recyclerView2, viewGroup, null, true);
                    }
                    RecyclerView.ViewHolder viewHolderLJII = this.D.LJII(viewGroup, i3, this.B, this);
                    if (viewHolderLJII != null) {
                        viewHolder = viewHolderLJII;
                    }
                    Intrinsics.checkNotNull(viewHolder);
                    return viewHolder;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
                public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i3) {
                    boolean z;
                    InterfaceC885650Yi0 interfaceC885650Yi0;
                    MusicModel musicModel;
                    C889980Yoz c889980Yoz;
                    int basicItemViewType = getBasicItemViewType(i3);
                    if (basicItemViewType == 514) {
                        this.G = i3;
                    }
                    Object obj = this.mItems.get(i3);
                    if (obj == null) {
                        return;
                    }
                    ItemMobParam itemMobParamAl1 = this.C.al1(i3, obj);
                    if (viewHolder instanceof InterfaceC869950Xxm) {
                        ((InterfaceC869950Xxm) viewHolder).LJJII(itemMobParamAl1);
                    }
                    if (basicItemViewType >= 999) {
                        SearchChooseMusicViewHandler searchChooseMusicViewHandler = this.F;
                        searchChooseMusicViewHandler.getClass();
                        if ((obj instanceof MusicModel) && (musicModel = (MusicModel) obj) != null) {
                            DynamicPatch dynamicPatch = musicModel.getDynamicPatch();
                            if (viewHolder instanceof C893560Yul) {
                                DynamicCardData dynamicCardData = new DynamicCardData();
                                Intrinsics.checkNotNull(dynamicPatch);
                                dynamicCardData.setDynamicPatch(C892470Yt0.LIZ(dynamicPatch));
                                C893560Yul c893560Yul = (C893560Yul) viewHolder;
                                c893560Yul.LJJII(itemMobParamAl1);
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                linkedHashMap.put("position", Integer.valueOf(i3));
                                linkedHashMap.put("itemMobParam", itemMobParamAl1);
                                linkedHashMap.put("logPbBean", itemMobParamAl1.LJIILL);
                                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                linkedHashMap2.put("storage_data", searchChooseMusicViewHandler.LIZLLL());
                                linkedHashMap2.put("storage_cache", searchChooseMusicViewHandler.LJIIIZ.LIZLLL.get(String.valueOf(i3)));
                                c893560Yul.t2(new C893960YvP(dynamicCardData, null, linkedHashMap2, linkedHashMap, null, 101), i3);
                            } else {
                                SearchBullet searchBullet = new SearchBullet(dynamicPatch, i3, itemMobParamAl1.LJIILL, null);
                                if ((viewHolder instanceof C889980Yoz) && (c889980Yoz = (C889980Yoz) viewHolder) != null) {
                                    c889980Yoz.o = searchChooseMusicViewHandler.LIZLLL();
                                    c889980Yoz.t2(searchBullet, searchChooseMusicViewHandler.LJIIIZ.LIZJ, "music_create");
                                }
                            }
                            SearchMusicBulletPlayerHelper searchMusicBulletPlayerHelperLJ = searchChooseMusicViewHandler.LJ();
                            if (searchMusicBulletPlayerHelperLJ != null) {
                                Music music = musicModel.getMusic();
                                List<Music> musicList = musicModel.getMusicList();
                                LogPbBean logPb = itemMobParamAl1.LJIILL;
                                Intrinsics.checkNotNullParameter(logPb, "logPb");
                                if (musicList != null && (!musicList.isEmpty())) {
                                    for (Music music2 : musicList) {
                                        if (music2 != null) {
                                            HashMap<String, Pair<Integer, LogPbBean>> map = searchMusicBulletPlayerHelperLJ.f12144m;
                                            String mid = music2.getMid();
                                            if (mid == null) {
                                                mid = "";
                                            }
                                            map.put(mid, new Pair<>(Integer.valueOf(i3), logPb));
                                        }
                                    }
                                } else if (music != null && music.getMid() != null) {
                                    HashMap<String, Pair<Integer, LogPbBean>> map2 = searchMusicBulletPlayerHelperLJ.f12144m;
                                    String mid2 = music.getMid();
                                    Intrinsics.checkNotNull(mid2);
                                    map2.put(mid2, new Pair<>(Integer.valueOf(i3), logPb));
                                }
                            }
                        }
                    } else {
                        SearchChooseMusicExtraInfo searchChooseMusicExtraInfo3 = this.D.g;
                        if (searchChooseMusicExtraInfo3 != null && (viewHolder instanceof InterfaceC885650Yi0) && (interfaceC885650Yi0 = (InterfaceC885650Yi0) viewHolder) != null) {
                            interfaceC885650Yi0.LLLLLZL(searchChooseMusicExtraInfo3);
                        }
                        if (i3 == this.G + 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        this.D.LIZLLL(viewHolder, basicItemViewType, obj, z, itemMobParamAl1);
                    }
                    if (i3 + 6 >= getItemCount()) {
                        this.E.invoke();
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(recyclerView, "mRecyclerView");
                    Intrinsics.checkNotNullParameter(searchChooseMusicModel2, "model");
                    Intrinsics.checkNotNullParameter(c885600Yhv2, "musicAdapterDelegate");
                    Intrinsics.checkNotNullParameter(aLambdaS852S0100000_21, "preLoadMoreFun");
                    this.B = recyclerView;
                    this.C = searchChooseMusicModel2;
                    this.D = c885600Yhv2;
                    this.E = aLambdaS852S0100000_21;
                    this.F = c885600Yhv2.f;
                    this.G = Integer.MIN_VALUE;
                }
            };
            this.e = r5;
            r5.o = this;
            recyclerView.setAdapter(r5);
            recyclerView.setLayoutManager(new LinearLayoutManager(context2));
            SearchChooseMusicViewHandler searchChooseMusicViewHandler = this.c.f;
            searchChooseMusicViewHandler.LJFF = recyclerView;
            C0ZGN.LIZJ = searchChooseMusicViewHandler.LJ();
        }
        SearchChooseMusicViewHandler searchChooseMusicViewHandler2 = this.c.f;
        searchChooseMusicViewHandler2.getClass();
        if (C894520YwJ.LJ("music_create")) {
            Fragment fragment = searchChooseMusicViewHandler2.LIZ;
            if (fragment != null && (context = fragment.getContext()) != null) {
                dynamicDocumentLIZ = TabDynamicDocumentFactory.LIZ.LIZ(new C893280YuJ(null, "music_create", null, searchChooseMusicViewHandler2.LIZ, context, new C885570Yhs(null), false, false, null, 1989));
            }
            searchChooseMusicViewHandler2.LJIIL = dynamicDocumentLIZ;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2ff2, viewGroup, false);
    }

    @Override // X.C1DNK
    public final void fL(String keyword, String searchType, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(searchType, "searchType");
        SearchChooseMusicModel searchChooseMusicModel = this.d;
        if (str == null) {
            str = "";
        }
        searchChooseMusicModel.getClass();
        searchChooseMusicModel.i = str;
        this.d.el1(StringsKt__StringsKt.trim((CharSequence) keyword).toString(), searchType, str2, str3);
        C0ZG6 c0zg6 = this.l;
        if (c0zg6 != null) {
            c0zg6.LIZ(keyword);
        }
        C885600Yhv c885600Yhv = this.c;
        c885600Yhv.f.LJI = keyword;
        c885600Yhv.LIZIZ();
        this.c.f.LJFF(false);
        SearchMusicBulletPlayerHelper searchMusicBulletPlayerHelper = (SearchMusicBulletPlayerHelper) this.f12143m.getValue();
        if (searchMusicBulletPlayerHelper != null) {
            searchMusicBulletPlayerHelper.f12144m.clear();
        }
    }
}
