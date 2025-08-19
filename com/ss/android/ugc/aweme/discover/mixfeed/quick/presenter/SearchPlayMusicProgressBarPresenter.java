package com.ss.android.ugc.aweme.discover.mixfeed.quick.presenter;

import X.C0QY6;
import X.C2201751Aza;
import X.C2201761Azb;
import X.InterfaceC2195491ApU;
import X.InterfaceC831590Wd0;
import Y.AObjectS182S0100000_46;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.quick.presenter.SearchPlayMusicProgressBarPresenter;
import com.ss.android.ugc.aweme.discover.mixfeed.quick.viewmodel.PlayListsViewModel;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.FixDraggingFlashSeekBar;
import com.ss.android.ugc.aweme.discover.model.SearchMusicAladdinPlayList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController;
import com.ss.android.ugc.aweme.musiclist.PlaybackStatus;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import com.ss.android.ugc.aweme.search.music.MusicPlayTimeMobEvent;
import com.ss.android.ugc.aweme.search.music.PlayMusicMobEvent;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class SearchPlayMusicProgressBarPresenter extends QPresenter {
    public FixDraggingFlashSeekBar b;
    public TextView c;
    public TextView d;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 340));
    public final AObjectS182S0100000_46 e = new AObjectS182S0100000_46(this, 40);
    public final AObjectS182S0100000_46 f = new AObjectS182S0100000_46(this, 39);
    public final C2201751Aza g = new InterfaceC2195491ApU() { // from class: X.1Aza
        @Override // X.InterfaceC2195491ApU
        public final void onCompletion() {
        }

        @Override // X.InterfaceC2195491ApU
        public final void onPlaybackTimeChangedFast(long j) {
        }

        @Override // X.InterfaceC2195491ApU
        public final void onCurrentPlayItemChanged(String id) {
            NextLiveData<SearchMusicAladdinPlayList> nextLiveData;
            SearchMusicAladdinPlayList value;
            List<MDMediaStruct> mediaList;
            Intrinsics.checkNotNullParameter(id, "id");
            PlayListsViewModel playListsViewModelT = this.a.T();
            if (playListsViewModelT != null && (nextLiveData = playListsViewModelT.b) != null && (value = nextLiveData.getValue()) != null && (mediaList = value.getMediaList()) != null) {
                Iterator<MDMediaStruct> it = mediaList.iterator();
                int i = 0;
                while (true) {
                    if (it.hasNext()) {
                        if (Intrinsics.areEqual(it.next().getId(), id)) {
                            break;
                        } else {
                            i++;
                        }
                    } else {
                        i = -1;
                        break;
                    }
                }
                Integer numValueOf = Integer.valueOf(i);
                if (numValueOf != null) {
                    SearchPlayMusicProgressBarPresenter searchPlayMusicProgressBarPresenter = this.a;
                    numValueOf.intValue();
                    PlayListsViewModel playListsViewModelT2 = searchPlayMusicProgressBarPresenter.T();
                    if (playListsViewModelT2 != null) {
                        playListsViewModelT2.el1(numValueOf.intValue(), searchPlayMusicProgressBarPresenter.getQContext().context(), false);
                        playListsViewModelT2.h.setValue(Integer.valueOf(numValueOf.intValue() - playListsViewModelT2.g));
                    }
                }
            }
        }

        @Override // X.InterfaceC2195491ApU
        public final void onPlaybackState(PlaybackStatus status) {
            Long lValueOf;
            String str;
            String str2;
            String str3;
            String strInvoke;
            String str4;
            Function1<? super Aweme, String> function1;
            MDMusic music;
            NextLiveData<Boolean> nextLiveData;
            Long lValueOf2;
            int duration;
            String str5;
            String str6;
            String str7;
            String strInvoke2;
            String str8;
            Function1<? super Aweme, String> function12;
            MDMusic music2;
            MDMusic music3;
            NextLiveData<Boolean> nextLiveData2;
            Intrinsics.checkNotNullParameter(status, "status");
            int i = C2199231AvW.LIZ[status.ordinal()];
            Integer numValueOf = null;
            if (i != 1) {
                if (i == 2) {
                    PlayListsViewModel playListsViewModelT = this.a.T();
                    if (playListsViewModelT != null && (nextLiveData2 = playListsViewModelT.f) != null) {
                        nextLiveData2.setValue(Boolean.FALSE);
                    }
                    PlayListsViewModel playListsViewModelT2 = this.a.T();
                    if (playListsViewModelT2 != null) {
                        long currentPlaybackTime = playListsViewModelT2.Zk1().getCurrentPlaybackTime();
                        long j = currentPlaybackTime - playListsViewModelT2.o;
                        MDMediaStruct value = playListsViewModelT2.c.getValue();
                        if (value != null && (music3 = value.getMusic()) != null) {
                            lValueOf2 = Long.valueOf(music3.getId());
                        } else {
                            lValueOf2 = null;
                        }
                        String strValueOf = String.valueOf(lValueOf2);
                        MDMediaStruct value2 = playListsViewModelT2.c.getValue();
                        if (value2 != null && (music2 = value2.getMusic()) != null) {
                            duration = music2.getDuration();
                        } else {
                            duration = 0;
                        }
                        int i2 = duration * 1000;
                        MusicPlayTimeMobEvent musicPlayTimeMobEvent = new MusicPlayTimeMobEvent();
                        ItemMobParam itemMobParam = playListsViewModelT2.j;
                        if (itemMobParam != null) {
                            str5 = itemMobParam.LJIILLIIL;
                        } else {
                            str5 = null;
                        }
                        musicPlayTimeMobEvent.LJJLIIIJL(str5);
                        ItemMobParam itemMobParam2 = playListsViewModelT2.j;
                        if (itemMobParam2 != null) {
                            str6 = itemMobParam2.LJIILJJIL;
                        } else {
                            str6 = null;
                        }
                        musicPlayTimeMobEvent.LJJLIIIJ(str6);
                        ItemMobParam itemMobParam3 = playListsViewModelT2.j;
                        if (itemMobParam3 != null) {
                            str7 = itemMobParam3.LJIIL;
                        } else {
                            str7 = null;
                        }
                        musicPlayTimeMobEvent.LJJLL(str7);
                        ItemMobParam itemMobParam4 = playListsViewModelT2.j;
                        if (itemMobParam4 != null && (function12 = itemMobParam4.LJIL) != null) {
                            strInvoke2 = function12.invoke(null);
                        } else {
                            strInvoke2 = null;
                        }
                        musicPlayTimeMobEvent.LJLI(strInvoke2);
                        ItemMobParam itemMobParam5 = playListsViewModelT2.j;
                        if (itemMobParam5 != null) {
                            str8 = itemMobParam5.LJFF;
                        } else {
                            str8 = null;
                        }
                        musicPlayTimeMobEvent.LJJZ(str8);
                        ItemMobParam itemMobParam6 = playListsViewModelT2.j;
                        if (itemMobParam6 != null) {
                            numValueOf = Integer.valueOf(itemMobParam6.LJIIZILJ);
                        }
                        musicPlayTimeMobEvent.LJJLIIJ(numValueOf);
                        musicPlayTimeMobEvent.LJJIJIIJI("general_search");
                        musicPlayTimeMobEvent.LJJIL(strValueOf);
                        musicPlayTimeMobEvent.LJJJLIIL(i2);
                        musicPlayTimeMobEvent.LJJI("stay_time", String.valueOf(Long.valueOf(j)));
                        musicPlayTimeMobEvent.post();
                        playListsViewModelT2.o = currentPlaybackTime;
                        return;
                    }
                    return;
                }
                return;
            }
            PlayListsViewModel playListsViewModelT3 = this.a.T();
            if (playListsViewModelT3 != null && (nextLiveData = playListsViewModelT3.f) != null) {
                nextLiveData.setValue(Boolean.TRUE);
            }
            PlayListsViewModel playListsViewModelT4 = this.a.T();
            if (playListsViewModelT4 == null) {
                return;
            }
            MDMediaStruct value3 = playListsViewModelT4.c.getValue();
            if (value3 != null && (music = value3.getMusic()) != null) {
                lValueOf = Long.valueOf(music.getId());
            } else {
                lValueOf = null;
            }
            String strValueOf2 = String.valueOf(lValueOf);
            PlayMusicMobEvent playMusicMobEvent = new PlayMusicMobEvent();
            ItemMobParam itemMobParam7 = playListsViewModelT4.j;
            if (itemMobParam7 != null) {
                str = itemMobParam7.LJIILLIIL;
            } else {
                str = null;
            }
            playMusicMobEvent.LJJLIIIJL(str);
            ItemMobParam itemMobParam8 = playListsViewModelT4.j;
            if (itemMobParam8 != null) {
                str2 = itemMobParam8.LJIILJJIL;
            } else {
                str2 = null;
            }
            playMusicMobEvent.LJJLIIIJ(str2);
            ItemMobParam itemMobParam9 = playListsViewModelT4.j;
            if (itemMobParam9 != null) {
                str3 = itemMobParam9.LJIIL;
            } else {
                str3 = null;
            }
            playMusicMobEvent.LJJLL(str3);
            ItemMobParam itemMobParam10 = playListsViewModelT4.j;
            if (itemMobParam10 != null && (function1 = itemMobParam10.LJIL) != null) {
                strInvoke = function1.invoke(null);
            } else {
                strInvoke = null;
            }
            playMusicMobEvent.LJLI(strInvoke);
            ItemMobParam itemMobParam11 = playListsViewModelT4.j;
            if (itemMobParam11 != null) {
                str4 = itemMobParam11.LJFF;
            } else {
                str4 = null;
            }
            playMusicMobEvent.LJJZ(str4);
            playMusicMobEvent.LJJI("list_item_id", strValueOf2);
            ItemMobParam itemMobParam12 = playListsViewModelT4.j;
            if (itemMobParam12 != null) {
                numValueOf = Integer.valueOf(itemMobParam12.LJIIZILJ);
            }
            playMusicMobEvent.LJJLIIJ(numValueOf);
            playMusicMobEvent.LJJIJIIJI("general_search");
            playMusicMobEvent.LJJIL(strValueOf2);
            playMusicMobEvent.post();
        }

        @Override // X.InterfaceC2195491ApU
        public final void onPlaybackTimeChanged(long j, long j2) {
            FixDraggingFlashSeekBar fixDraggingFlashSeekBar = this.a.b;
            if (fixDraggingFlashSeekBar != null) {
                fixDraggingFlashSeekBar.setProgress((int) (j / 1000));
            }
            TextView textView = this.a.c;
            if (textView != null) {
                textView.setText(C0QY6.LIZ((int) j));
            }
            TextView textView2 = this.a.d;
            if (textView2 != null) {
                textView2.setText(C0QY6.LIZ((int) (j2 - j)));
            }
        }
    };
    public final C2201761Azb h = new InterfaceC831590Wd0() { // from class: X.1Azb
        @Override // X.InterfaceC831590Wd0
        public final void LIZ() {
        }

        @Override // X.InterfaceC831590Wd0
        public final void onStartTrackingTouch() {
            ItemMobParam itemMobParam;
            Long lValueOf;
            String str;
            String str2;
            String str3;
            String strInvoke;
            String str4;
            Function1<? super Aweme, String> function1;
            NextLiveData<MDMediaStruct> nextLiveData;
            MDMediaStruct value;
            MDMusic music;
            SearchPlayMusicProgressBarPresenter searchPlayMusicProgressBarPresenter = this.LIZ;
            PlayListsViewModel playListsViewModelT = searchPlayMusicProgressBarPresenter.T();
            Integer numValueOf = null;
            if (playListsViewModelT != null) {
                itemMobParam = playListsViewModelT.j;
            } else {
                itemMobParam = null;
            }
            PlayListsViewModel playListsViewModelT2 = searchPlayMusicProgressBarPresenter.T();
            if (playListsViewModelT2 != null && (nextLiveData = playListsViewModelT2.c) != null && (value = nextLiveData.getValue()) != null && (music = value.getMusic()) != null) {
                lValueOf = Long.valueOf(music.getId());
            } else {
                lValueOf = null;
            }
            SearchResultClickMobEvent searchResultClickMobEvent = new SearchResultClickMobEvent(itemMobParam);
            if (itemMobParam != null) {
                str = itemMobParam.LJIILLIIL;
            } else {
                str = null;
            }
            searchResultClickMobEvent.LJJLIIIJL(str);
            if (itemMobParam != null) {
                str2 = itemMobParam.LJIILJJIL;
            } else {
                str2 = null;
            }
            searchResultClickMobEvent.LJJLIIIJ(str2);
            if (itemMobParam != null) {
                str3 = itemMobParam.LJIIL;
            } else {
                str3 = null;
            }
            searchResultClickMobEvent.LJJLL(str3);
            if (itemMobParam != null && (function1 = itemMobParam.LJIL) != null) {
                strInvoke = function1.invoke(null);
            } else {
                strInvoke = null;
            }
            searchResultClickMobEvent.LJLI(strInvoke);
            if (itemMobParam != null) {
                str4 = itemMobParam.LJFF;
            } else {
                str4 = null;
            }
            searchResultClickMobEvent.LJJZ(str4);
            searchResultClickMobEvent.LJLLILLLL(String.valueOf(lValueOf));
            searchResultClickMobEvent.LJLLJ("music_player");
            searchResultClickMobEvent.LJJI("button_type", "click_progress");
            if (itemMobParam != null) {
                numValueOf = Integer.valueOf(itemMobParam.LJIIZILJ);
            }
            searchResultClickMobEvent.LJJLIIJ(numValueOf);
            searchResultClickMobEvent.LJJIJIIJI("general_search");
            searchResultClickMobEvent.LJLLI(ProfileManager.VERSION);
            searchResultClickMobEvent.LJZ("music_songlist");
            searchResultClickMobEvent.post();
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x005e  */
        /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
        @Override // X.InterfaceC831590Wd0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LIZIZ(com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.FixDraggingFlashSeekBar r6) {
            /*
                r5 = this;
                r4 = 0
                if (r6 == 0) goto L66
                int r0 = r6.getProgress()
                java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            Lb:
                r3 = 0
                if (r1 == 0) goto L3e
                int r0 = r6.getMax()
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                boolean r1 = r1.equals(r0)
                r0 = 1
                if (r1 != r0) goto L40
                com.ss.android.ugc.aweme.discover.mixfeed.quick.presenter.SearchPlayMusicProgressBarPresenter r0 = r5.LIZ
                com.ss.android.ugc.aweme.discover.mixfeed.quick.viewmodel.PlayListsViewModel r0 = r0.T()
                if (r0 == 0) goto L30
                com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController r2 = r0.Zk1()
                if (r2 == 0) goto L30
                r0 = 0
                r2.LIZIZ(r0, r4)
            L30:
                com.ss.android.ugc.aweme.discover.mixfeed.quick.presenter.SearchPlayMusicProgressBarPresenter r0 = r5.LIZ
                android.widget.TextView r1 = r0.c
                if (r1 == 0) goto L3d
                java.lang.String r0 = X.C0QY6.LIZ(r3)
                r1.setText(r0)
            L3d:
                return
            L3e:
                if (r6 == 0) goto L44
            L40:
                int r3 = r6.getProgress()
            L44:
                int r3 = r3 * 1000
                com.ss.android.ugc.aweme.discover.mixfeed.quick.presenter.SearchPlayMusicProgressBarPresenter r0 = r5.LIZ
                com.ss.android.ugc.aweme.discover.mixfeed.quick.viewmodel.PlayListsViewModel r0 = r0.T()
                if (r0 == 0) goto L58
                com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController r2 = r0.Zk1()
                if (r2 == 0) goto L58
                long r0 = (long) r3
                r2.LIZIZ(r0, r4)
            L58:
                com.ss.android.ugc.aweme.discover.mixfeed.quick.presenter.SearchPlayMusicProgressBarPresenter r0 = r5.LIZ
                android.widget.TextView r1 = r0.c
                if (r1 == 0) goto L3d
                java.lang.String r0 = X.C0QY6.LIZ(r3)
                r1.setText(r0)
                return
            L66:
                r1 = r4
                goto Lb
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C2201761Azb.LIZIZ(com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.FixDraggingFlashSeekBar):void");
        }
    };

    public final PlayListsViewModel T() {
        return (PlayListsViewModel) this.a.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        NextLiveData<Long> nextLiveData;
        NextLiveData<MDMediaStruct> nextLiveData2;
        super.onUnBind();
        PlayListsViewModel playListsViewModelT = T();
        if (playListsViewModelT != null && (nextLiveData2 = playListsViewModelT.c) != null) {
            nextLiveData2.removeObserver(this.e);
        }
        PlayListsViewModel playListsViewModelT2 = T();
        if (playListsViewModelT2 != null && (nextLiveData = playListsViewModelT2.i) != null) {
            nextLiveData.removeObserver(this.f);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        NextLiveData<MDMediaStruct> nextLiveData;
        MDMediaStruct value;
        NextLiveData<Long> nextLiveData2;
        NextLiveData<MDMediaStruct> nextLiveData3;
        IMusicListPlayerController iMusicListPlayerControllerZk1;
        int duration;
        this.b = (FixDraggingFlashSeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.progress_bar);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.fgu);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.vyg);
        FixDraggingFlashSeekBar fixDraggingFlashSeekBar = this.b;
        if (fixDraggingFlashSeekBar != null) {
            fixDraggingFlashSeekBar.setOnSeekBarChangeListener(this.h);
        }
        PlayListsViewModel playListsViewModelT = T();
        if (playListsViewModelT != null && (nextLiveData = playListsViewModelT.c) != null && (value = nextLiveData.getValue()) != null) {
            TextView textView = this.c;
            if (textView != null) {
                textView.setText("00:00");
            }
            FixDraggingFlashSeekBar fixDraggingFlashSeekBar2 = this.b;
            int duration2 = 0;
            if (fixDraggingFlashSeekBar2 != null) {
                MDMusic music = value.getMusic();
                if (music != null) {
                    duration = music.getDuration();
                } else {
                    duration = 0;
                }
                fixDraggingFlashSeekBar2.setMax(duration);
            }
            FixDraggingFlashSeekBar fixDraggingFlashSeekBar3 = this.b;
            if (fixDraggingFlashSeekBar3 != null) {
                fixDraggingFlashSeekBar3.setProgress(0);
            }
            TextView textView2 = this.d;
            if (textView2 != null) {
                MDMusic music2 = value.getMusic();
                if (music2 != null) {
                    duration2 = music2.getDuration();
                }
                textView2.setText(C0QY6.LIZ(duration2));
            }
            PlayListsViewModel playListsViewModelT2 = T();
            if (playListsViewModelT2 != null && (iMusicListPlayerControllerZk1 = playListsViewModelT2.Zk1()) != null) {
                iMusicListPlayerControllerZk1.LJJIIZI(this.g);
            }
            PlayListsViewModel playListsViewModelT3 = T();
            if (playListsViewModelT3 != null && (nextLiveData3 = playListsViewModelT3.c) != null) {
                nextLiveData3.observe(getQContext().lifecycleOwner(), this.e);
            }
            PlayListsViewModel playListsViewModelT4 = T();
            if (playListsViewModelT4 != null && (nextLiveData2 = playListsViewModelT4.i) != null) {
                nextLiveData2.observe(getQContext().lifecycleOwner(), this.f);
            }
        }
    }
}
