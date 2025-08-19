package com.ss.android.ugc.aweme.discover.mixfeed.quick.presenter;

import X.C0YIN;
import X.InterfaceC1341470ku6;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS82S0100000_46;
import Y.AObjectS182S0100000_46;
import android.os.Bundle;
import android.util.TypedValue;
import android.widget.Button;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.discover.mixfeed.quick.viewmodel.PlayListsViewModel;
import com.ss.android.ugc.aweme.discover.model.SearchMusicAladdinPlayList;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.CollectStatus;
import com.ss.android.ugc.aweme.favorites.presenter.CollectActionPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes42.dex */
public final class SearchPlayMusicInfoPresenter extends QPresenter {
    public TextView b;
    public TextView c;
    public TextView d;
    public Button e;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 338));
    public final CollectActionPresenter f = new CollectActionPresenter();
    public final AObjectS182S0100000_46 g = new AObjectS182S0100000_46(this, 36);
    public final AObjectS182S0100000_46 h = new AObjectS182S0100000_46(this, 37);

    public final PlayListsViewModel V() {
        return (PlayListsViewModel) this.a.getValue();
    }

    public final MDMediaStruct U() {
        NextLiveData<MDMediaStruct> nextLiveData;
        PlayListsViewModel playListsViewModelV = V();
        if (playListsViewModelV != null && (nextLiveData = playListsViewModelV.c) != null) {
            return nextLiveData.getValue();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        NextLiveData<MDMediaStruct> nextLiveData;
        NextLiveData<CollectStatus> nextLiveData2;
        super.onUnBind();
        PlayListsViewModel playListsViewModelV = V();
        if (playListsViewModelV != null && (nextLiveData2 = playListsViewModelV.e) != null) {
            nextLiveData2.removeObserver(this.g);
        }
        PlayListsViewModel playListsViewModelV2 = V();
        if (playListsViewModelV2 != null && (nextLiveData = playListsViewModelV2.c) != null) {
            nextLiveData.removeObserver(this.h);
        }
    }

    public final void X() {
        SearchMusicAladdinPlayList value;
        List<MDMediaStruct> mediaList;
        if (U() == null) {
            return;
        }
        MDMediaStruct mDMediaStructU = U();
        Intrinsics.checkNotNull(mDMediaStructU);
        MDMusic music = mDMediaStructU.getMusic();
        if (music != null && music.getCollectStatus() == 1) {
            MDMediaStruct mDMediaStructU2 = U();
            Intrinsics.checkNotNull(mDMediaStructU2);
            MDMusic music2 = mDMediaStructU2.getMusic();
            if (music2 != null) {
                music2.setCollectStatus(0);
            }
            Button button = this.e;
            if (button != null) {
                button.setBackgroundResource(R.drawable.__res_0x7f08566c);
            }
        } else {
            MDMediaStruct mDMediaStructU3 = U();
            Intrinsics.checkNotNull(mDMediaStructU3);
            MDMusic music3 = mDMediaStructU3.getMusic();
            if (music3 != null) {
                music3.setCollectStatus(1);
            }
            Button button2 = this.e;
            if (button2 != null) {
                button2.setBackgroundResource(R.drawable.__res_0x7f085669);
            }
        }
        PlayListsViewModel playListsViewModelV = V();
        if (playListsViewModelV != null && (value = playListsViewModelV.b.getValue()) != null && (mediaList = value.getMediaList()) != null) {
            IMusicListPlayerController.DefaultImpls.updatePlaylist$default(playListsViewModelV.Zk1(), mediaList, null, playListsViewModelV.Zk1().getCurrent(), null, null, 24, null);
        }
    }

    public final void T() {
        int i;
        ItemMobParam itemMobParam;
        Long lValueOf;
        String str;
        String str2;
        String str3;
        String str4;
        String strInvoke;
        String str5;
        Function1<? super Aweme, String> function1;
        NextLiveData<MDMediaStruct> nextLiveData;
        MDMediaStruct value;
        MDMusic music;
        if (U() == null) {
            return;
        }
        Integer numValueOf = null;
        if (!AccountProxyService.userService().isLogin()) {
            AccountProxyService.showLogin(getQContext().activity(), "general_search", "general_search_aladdin", null, new AccountProxyService.OnLoginCallback() { // from class: X.05Ob
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                    AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    this.a.T();
                }
            });
            return;
        }
        this.f.setEnterFrom("general_search");
        MDMediaStruct mDMediaStructU = U();
        Intrinsics.checkNotNull(mDMediaStructU);
        MDMusic music2 = mDMediaStructU.getMusic();
        boolean z = false;
        if (music2 != null && music2.getCollectStatus() == 1) {
            i = 1;
        } else {
            i = 0;
        }
        final int i2 = i ^ 1;
        X();
        this.f.LJJ(new InterfaceC1341470ku6() { // from class: X.0uG9
            @Override // X.InterfaceC1341470ku6
            public final void onCollectFailed(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.X();
            }

            @Override // X.InterfaceC1341470ku6
            public final void onCollectSuccess(BaseResponse baseResponse) {
                if (i2 == 1) {
                    DuxToast.showText(this.getQContext().context(), R.string.__res_0x7f1115c4);
                } else {
                    DuxToast.showText(this.getQContext().context(), R.string.__res_0x7f110fa2);
                }
            }
        });
        CollectActionPresenter collectActionPresenter = this.f;
        MDMediaStruct mDMediaStructU2 = U();
        Intrinsics.checkNotNull(mDMediaStructU2);
        collectActionPresenter.sendRequest(1, mDMediaStructU2.getId(), Integer.valueOf(i2));
        if (i2 == 1) {
            z = true;
        }
        PlayListsViewModel playListsViewModelV = V();
        if (playListsViewModelV != null) {
            itemMobParam = playListsViewModelV.j;
        } else {
            itemMobParam = null;
        }
        PlayListsViewModel playListsViewModelV2 = V();
        if (playListsViewModelV2 != null && (nextLiveData = playListsViewModelV2.c) != null && (value = nextLiveData.getValue()) != null && (music = value.getMusic()) != null) {
            lValueOf = Long.valueOf(music.getId());
        } else {
            lValueOf = null;
        }
        if (z) {
            str = "click_favourite_music";
        } else {
            str = "click_cancel_favourite";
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
        searchResultClickMobEvent.LJLLILLLL(String.valueOf(lValueOf));
        searchResultClickMobEvent.LJLLJ("music_player");
        if (itemMobParam != null) {
            numValueOf = Integer.valueOf(itemMobParam.LJIIZILJ);
        }
        searchResultClickMobEvent.LJJLIIJ(numValueOf);
        searchResultClickMobEvent.LJJIJIIJI("general_search");
        searchResultClickMobEvent.LJLLI(ProfileManager.VERSION);
        searchResultClickMobEvent.LJZ("music_songlist");
        searchResultClickMobEvent.LJJI("button_type", str);
        searchResultClickMobEvent.post();
    }

    public static boolean W(MDMediaStruct mDMediaStruct) {
        MDMusic music;
        if (mDMediaStruct == null) {
            return false;
        }
        if ((!Intrinsics.areEqual(mDMediaStruct.getMediaType(), "3") && !Intrinsics.areEqual(mDMediaStruct.getMediaType(), "3")) || (music = mDMediaStruct.getMusic()) == null || music.pgcMusicType != 1) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        NextLiveData<MDMediaStruct> nextLiveData;
        NextLiveData<CollectStatus> nextLiveData2;
        int i;
        int i2;
        String musicName;
        MDMusic music;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), new ACListenerS82S0100000_46(this, 11));
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.rtd);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.rum);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.rp3);
        this.e = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.d5k);
        TextView textView = this.b;
        String authorName = null;
        if (textView != null) {
            MDMediaStruct mDMediaStructU = U();
            if (mDMediaStructU != null && (music = mDMediaStructU.getMusic()) != null) {
                musicName = music.getMusicName();
            } else {
                musicName = null;
            }
            textView.setText(musicName);
        }
        TextView textView2 = this.c;
        if (textView2 != null) {
            if (W(U())) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            textView2.setVisibility(i2);
        }
        MDMediaStruct mDMediaStructU2 = U();
        if (mDMediaStructU2 != null) {
            TextView textView3 = this.d;
            if (textView3 != null) {
                MDMusic music2 = mDMediaStructU2.getMusic();
                if (music2 != null) {
                    authorName = music2.getAuthorName();
                }
                textView3.setText(authorName);
            }
            Button button = this.e;
            if (button != null) {
                MDMusic music3 = mDMediaStructU2.getMusic();
                if (music3 != null && music3.isCollected()) {
                    i = R.drawable.__res_0x7f085669;
                } else {
                    i = R.drawable.__res_0x7f08566c;
                }
                button.setBackgroundResource(i);
                float f = 44;
                C0YIN.LIZJ(this.e, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), false);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS40S0100000_2(this, 1854));
            }
            PlayListsViewModel playListsViewModelV = V();
            if (playListsViewModelV != null && (nextLiveData2 = playListsViewModelV.e) != null) {
                nextLiveData2.observe(getQContext().lifecycleOwner(), this.g);
            }
            PlayListsViewModel playListsViewModelV2 = V();
            if (playListsViewModelV2 != null && (nextLiveData = playListsViewModelV2.c) != null) {
                nextLiveData.observe(getQContext().lifecycleOwner(), this.h);
            }
        }
    }
}
