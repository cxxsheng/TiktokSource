package com.ss.android.ugc.aweme.discover.mixfeed.quick.presenter;

import X.C0YN2;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS182S0100000_46;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.Button;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.PlaylistPicURLStruct;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.apibean.SongListOwnerInfo;
import com.ss.android.ugc.aweme.discover.mixfeed.quick.viewmodel.PlayListsViewModel;
import com.ss.android.ugc.aweme.discover.model.PlayListSearchInfo;
import com.ss.android.ugc.aweme.discover.model.SearchMusicAladdinPlayList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes42.dex */
public final class SearchPlayMusicListInfoPresenter extends QPresenter {
    public SmartImageView b;
    public TextView c;
    public TextView d;
    public Button e;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 339));
    public final AObjectS182S0100000_46 f = new AObjectS182S0100000_46(this, 38);

    public final PlayListsViewModel U() {
        return (PlayListsViewModel) this.a.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        NextLiveData<SearchMusicAladdinPlayList> nextLiveData;
        super.onUnBind();
        PlayListsViewModel playListsViewModelU = U();
        if (playListsViewModelU != null && (nextLiveData = playListsViewModelU.b) != null) {
            nextLiveData.removeObserver(this.f);
        }
    }

    public final void T() {
        NextLiveData<SearchMusicAladdinPlayList> nextLiveData;
        SearchMusicAladdinPlayList value;
        PlayListSearchInfo playListSearchInfo;
        String playListPageSchema;
        PlayListsViewModel playListsViewModelU = U();
        if (playListsViewModelU != null && (nextLiveData = playListsViewModelU.b) != null && (value = nextLiveData.getValue()) != null && (playListSearchInfo = value.getPlayListSearchInfo()) != null && (playListPageSchema = playListSearchInfo.getPlayListPageSchema()) != null) {
            String str = (String) CollectionsKt___CollectionsKt.last(StringsKt__StringsKt.split$default((CharSequence) playListPageSchema, new String[]{"/"}, false, 0, 6, (Object) null));
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getQContext().context(), StringsKt__StringsKt.removeSuffix(playListPageSchema, (CharSequence) str));
            smartRouteBuildRoute.withParam("intent_key_playlist_id", str);
            smartRouteBuildRoute.open();
            V("click_list_detail");
        }
    }

    public final void V(String str) {
        ItemMobParam itemMobParam;
        String playListId;
        String str2;
        String str3;
        String str4;
        String strInvoke;
        String str5;
        Function1<? super Aweme, String> function1;
        NextLiveData<SearchMusicAladdinPlayList> nextLiveData;
        SearchMusicAladdinPlayList value;
        PlayListSearchInfo playListSearchInfo;
        PlayListsViewModel playListsViewModelU = U();
        Integer numValueOf = null;
        if (playListsViewModelU != null) {
            itemMobParam = playListsViewModelU.j;
        } else {
            itemMobParam = null;
        }
        PlayListsViewModel playListsViewModelU2 = U();
        if (playListsViewModelU2 != null && (nextLiveData = playListsViewModelU2.b) != null && (value = nextLiveData.getValue()) != null && (playListSearchInfo = value.getPlayListSearchInfo()) != null) {
            playListId = playListSearchInfo.getPlayListId();
        } else {
            playListId = null;
        }
        SearchResultClickMobEvent searchResultClickMobEvent = new SearchResultClickMobEvent(itemMobParam);
        if (itemMobParam != null) {
            str2 = itemMobParam.LJIILLIIL;
        } else {
            str2 = null;
        }
        searchResultClickMobEvent.LJJLIIIJL(str2);
        if (itemMobParam != null) {
            str3 = itemMobParam.LJIILJJIL;
        } else {
            str3 = null;
        }
        searchResultClickMobEvent.LJJLIIIJ(str3);
        if (itemMobParam != null) {
            str4 = itemMobParam.LJIIL;
        } else {
            str4 = null;
        }
        searchResultClickMobEvent.LJJLL(str4);
        if (itemMobParam != null && (function1 = itemMobParam.LJIL) != null) {
            strInvoke = function1.invoke(null);
        } else {
            strInvoke = null;
        }
        searchResultClickMobEvent.LJLI(strInvoke);
        if (itemMobParam != null) {
            str5 = itemMobParam.LJFF;
        } else {
            str5 = null;
        }
        searchResultClickMobEvent.LJJZ(str5);
        searchResultClickMobEvent.LJLLILLLL(playListId);
        searchResultClickMobEvent.LJLLJ("list");
        searchResultClickMobEvent.LJJI("button_type", str);
        if (itemMobParam != null) {
            numValueOf = Integer.valueOf(itemMobParam.LJIIZILJ);
        }
        searchResultClickMobEvent.LJJLIIJ(numValueOf);
        searchResultClickMobEvent.LJJIJIIJI("general_search");
        searchResultClickMobEvent.LJLLI(ProfileManager.VERSION);
        searchResultClickMobEvent.LJZ("music_songlist");
        searchResultClickMobEvent.post();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        NextLiveData<SearchMusicAladdinPlayList> nextLiveData;
        NextLiveData<SearchMusicAladdinPlayList> nextLiveData2;
        SearchMusicAladdinPlayList value;
        List<String> urlList;
        Long lValueOf;
        SongListOwnerInfo ownerInfo;
        String title;
        PlaylistPicURLStruct picUrl;
        PlayListsViewModel playListsViewModelU;
        NextLiveData<List<SearchMusicAladdinPlayList>> nextLiveData3;
        List<SearchMusicAladdinPlayList> value2;
        this.b = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.rs8);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.rs__res_0x7f0a75a3);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.rs__res_0x7f0a75a0);
        this.e = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.zpz);
        SmartImageView smartImageView = this.b;
        if (smartImageView != null) {
            C0YN2.LJIIJ(smartImageView, 6, true, true, true, true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, new ACListenerS40S0100000_2(this, 1855));
        }
        Button button = this.e;
        if (button != null && (playListsViewModelU = U()) != null && (nextLiveData3 = playListsViewModelU.a) != null && (value2 = nextLiveData3.getValue()) != null) {
            if (value2.size() > 1) {
                Button button2 = this.e;
                if (button2 != null) {
                    button2.setVisibility(0);
                }
                C0YN2.LJIIJ(button, 8, true, true, true, true);
            } else {
                Button button3 = this.e;
                if (button3 != null) {
                    button3.setVisibility(8);
                }
            }
        }
        PlayListsViewModel playListsViewModelU2 = U();
        if (playListsViewModelU2 != null && (nextLiveData2 = playListsViewModelU2.b) != null && (value = nextLiveData2.getValue()) != null) {
            SongListInfo playListInfo = value.getPlayListInfo();
            String nickname = null;
            if (playListInfo != null && (picUrl = playListInfo.getPicUrl()) != null) {
                urlList = picUrl.getUrlList();
            } else {
                urlList = null;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(urlList));
            lightenImageRequestBuilderLoad.into(this.b);
            lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
            lightenImageRequestBuilderLoad.display();
            TextView textView = this.c;
            if (textView != null) {
                SongListInfo playListInfo2 = value.getPlayListInfo();
                if (playListInfo2 != null) {
                    title = playListInfo2.getTitle();
                } else {
                    title = null;
                }
                textView.setText(title);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 1856));
            }
            TextView textView2 = this.d;
            if (textView2 != null) {
                Context context = getQContext().context();
                Object[] objArr = new Object[2];
                SongListInfo playListInfo3 = value.getPlayListInfo();
                if (playListInfo3 != null) {
                    lValueOf = Long.valueOf(playListInfo3.getSongCount());
                } else {
                    lValueOf = null;
                }
                objArr[0] = String.valueOf(lValueOf);
                SongListInfo playListInfo4 = value.getPlayListInfo();
                if (playListInfo4 != null && (ownerInfo = playListInfo4.getOwnerInfo()) != null) {
                    nickname = ownerInfo.getNickname();
                }
                objArr[1] = nickname;
                textView2.setText(context.getString(R.string.__res_0x7f117931, objArr));
            }
        }
        PlayListsViewModel playListsViewModelU3 = U();
        if (playListsViewModelU3 != null && (nextLiveData = playListsViewModelU3.b) != null) {
            nextLiveData.observe(getQContext().lifecycleOwner(), this.f);
        }
        Button button4 = this.e;
        if (button4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button4, new ACListenerS40S0100000_2(this, 1857));
        }
    }
}
