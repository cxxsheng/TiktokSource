package com.ss.android.ugc.aweme.music.uipack.panel.list.tabs;

import X.C08NG;
import X.C0XNL;
import X.C1473905j4;
import X.C1DSB;
import X.C1DTC;
import X.C1DTM;
import X.C1DTO;
import X.C1DU3;
import X.C2259101DNp;
import X.C2259911DQs;
import X.C639020OvB;
import X.InterfaceC2199501Avx;
import X.InterfaceC2259851DQm;
import X.InterfaceC2260471DSw;
import X.InterfaceC2260511DTa;
import X.InterfaceC2260521DTb;
import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.music.aimusic.IAIChooseMusicManager;
import com.ss.android.ugc.aweme.music.event.MusicEditMobParams;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.BaseMusicListView;
import com.ss.android.ugc.aweme.tools.biz.effect.VolumeAdjustmentOpt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public abstract class BaseMusicListView<T extends C1DTM> extends RelativeLayout implements InterfaceC2260521DTb<RelativeLayout> {
    public static final /* synthetic */ int A = 0;
    public T a;
    public RecyclerView b;
    public C1DTC c;
    public MusicBuzModel d;
    public boolean e;
    public long f;
    public InterfaceC2260511DTa g;
    public boolean h;
    public InterfaceC2199501Avx i;
    public boolean j;
    public String k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public long f11404m;
    public long n;
    public boolean o;
    public boolean p;
    public List<String> q;
    public String r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public C1DU3 f11405t;
    public InterfaceC2260471DSw u;
    public final Lazy v;
    public MusicEditMobParams w;
    public Map<String, String> x;
    public int y;
    public boolean z;

    public void LJIIL(BaseMusicListView rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    public void LJIILIIL(int i, Point pressPoint, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(pressPoint, "pressPoint");
    }

    /* renamed from: getAdapter, reason: collision with other method in class */
    public abstract RecyclerView.Adapter<?> mo945getAdapter();

    public abstract int getContainerLayoutId();

    public abstract /* synthetic */ int getCurrentMusicSelectTab();

    public abstract int getRecyclerViewLayoutId();

    public abstract /* synthetic */ String getTabName();

    public final String getBanMusicId() {
        return this.r;
    }

    public final long getDuration() {
        return this.f;
    }

    public final boolean getForceUseDownloader() {
        return this.j;
    }

    public final MusicEditMobParams getMMusicEditMobParams() {
        return this.w;
    }

    public final InterfaceC2260471DSw getMOnMusicPanelListClickListener() {
        return this.u;
    }

    public final RecyclerView getMRvwMusicContainer() {
        return this.b;
    }

    public final C1DTC getMusicContentViewListener() {
        return this.c;
    }

    public final Map<String, String> getMusicExtraMobParams() {
        return this.x;
    }

    public final List<String> getMvThemeMusicIds() {
        return this.q;
    }

    @Override // X.InterfaceC2260521DTb
    public RecyclerView getRvwMusicContainer() {
        return this.b;
    }

    public final boolean getShouldSelectedMusicInsetIntoRec() {
        return this.s;
    }

    public final C08NG getItemClickListenerImpl() {
        return new C08NG(this) { // from class: X.1DTG
            public final /* synthetic */ BaseMusicListView<T> LIZ;

            @Override // X.C08NG
            public final void LIZIZ() {
            }

            {
                this.LIZ = this;
            }

            @Override // X.C08NG
            public final void LJ(int i) {
                String mid;
                int iIntValue;
                Music music;
                MusicBuzModel musicBuzModelLLLLLLJ = this.LIZ.getAdapter().LLLLLLJ(i);
                InterfaceC2260471DSw mOnMusicPanelListClickListener = this.LIZ.getMOnMusicPanelListClickListener();
                if (mOnMusicPanelListClickListener != null) {
                    mOnMusicPanelListClickListener.LJJIL(musicBuzModelLLLLLLJ);
                }
                MusicEditMobParams mMusicEditMobParams = this.LIZ.getMMusicEditMobParams();
                if (musicBuzModelLLLLLLJ == null || (music = musicBuzModelLLLLLLJ.getMusic()) == null || (mid = music.getMid()) == null) {
                    mid = "";
                }
                Integer numLIZ = this.LIZ.getAiChooseMusicManager().LJIILIIL().LIZ();
                if (numLIZ != null) {
                    iIntValue = numLIZ.intValue();
                } else {
                    iIntValue = 0;
                }
                String tabName = this.LIZ.getTabName();
                String musicSelectFrom = this.LIZ.getMusicSelectFrom();
                if (musicBuzModelLLLLLLJ != null) {
                    musicBuzModelLLLLLLJ.getPresenterDuration();
                }
                this.LIZ.getDuration();
                if (musicBuzModelLLLLLLJ != null) {
                    musicBuzModelLLLLLLJ.getMusic();
                    Music music2 = musicBuzModelLLLLLLJ.getMusic();
                    if (music2 != null) {
                        music2.getPreviewStartTime();
                    }
                }
                Music music3 = null;
                boolean zBooleanValue = ((Boolean) C639020OvB.LIZ(null).getFirst()).booleanValue();
                if (musicBuzModelLLLLLLJ != null) {
                    musicBuzModelLLLLLLJ.getPresenterDuration();
                }
                this.LIZ.getDuration();
                if (musicBuzModelLLLLLLJ != null) {
                    musicBuzModelLLLLLLJ.getMusic();
                    Music music4 = musicBuzModelLLLLLLJ.getMusic();
                    if (music4 != null) {
                        music4.getPreviewStartTime();
                    }
                }
                Double d = (Double) C639020OvB.LIZ(null).getSecond();
                BaseMusicListView<T> baseMusicListView = this.LIZ;
                if (musicBuzModelLLLLLLJ != null) {
                    music3 = musicBuzModelLLLLLLJ.getMusic();
                }
                C1DSB.LJII(mMusicEditMobParams, mid, iIntValue, i, tabName, musicSelectFrom, zBooleanValue, d, Boolean.valueOf(baseMusicListView.LJIIIZ(music3)));
            }

            @Override // X.C08NG
            public final void LIZJ(View ivCollect, MusicBuzModel musicBuzModel) {
                Intrinsics.checkNotNullParameter(ivCollect, "ivCollect");
                C1DTC musicContentViewListener = this.LIZ.getMusicContentViewListener();
                if (musicContentViewListener != null) {
                    musicContentViewListener.LIZIZ(ivCollect, musicBuzModel);
                }
            }

            @Override // X.C08NG
            public final void LIZLLL(View view, MusicBuzModel musicBuzModel) {
                Intrinsics.checkNotNullParameter(view, "view");
                RecyclerView mRvwMusicContainer = this.LIZ.getMRvwMusicContainer();
                if (mRvwMusicContainer != null) {
                    mRvwMusicContainer.setEnabled(false);
                }
                InterfaceC2260471DSw mOnMusicPanelListClickListener = this.LIZ.getMOnMusicPanelListClickListener();
                if (mOnMusicPanelListClickListener != null) {
                    mOnMusicPanelListClickListener.LJJJ(musicBuzModel);
                }
            }

            @Override // X.C08NG
            public final void LJI(View ivLyrics, MusicBuzModel musicBuzModel) {
                String str;
                Intrinsics.checkNotNullParameter(ivLyrics, "ivLyrics");
                BaseMusicListView<T> baseMusicListView = this.LIZ;
                baseMusicListView.getClass();
                if (musicBuzModel != null && !TextUtils.isEmpty(musicBuzModel.getMusic().getLrcUrl())) {
                    if (ivLyrics.isSelected()) {
                        C1DTC musicContentViewListener = baseMusicListView.getMusicContentViewListener();
                        if (musicContentViewListener != null) {
                            musicContentViewListener.LJFF(1);
                        }
                    } else {
                        C1DTC musicContentViewListener2 = baseMusicListView.getMusicContentViewListener();
                        if (musicContentViewListener2 != null) {
                            musicContentViewListener2.LJFF(2);
                        }
                    }
                    ivLyrics.setSelected(!ivLyrics.isSelected());
                    baseMusicListView.o = ivLyrics.isSelected();
                    boolean zIsSelected = ivLyrics.isSelected();
                    InterfaceC2260471DSw interfaceC2260471DSw = baseMusicListView.u;
                    if (interfaceC2260471DSw != null) {
                        if (baseMusicListView.y == 0) {
                            str = "recommend";
                        } else {
                            str = "recommend_favourite";
                        }
                        interfaceC2260471DSw.LJIJJ(musicBuzModel, str, zIsSelected, true, true);
                    }
                }
            }

            @Override // X.C08NG
            public final void LIZ(int i, View view) {
                int iIntValue;
                String mid;
                int iIntValue2;
                RecyclerView.LayoutManager layoutManager;
                View viewFindViewByPosition;
                String musicName;
                Music music;
                Music music2;
                String mid2;
                MusicBuzModel musicBuzModelLJI;
                Intrinsics.checkNotNullParameter(view, "view");
                BaseMusicListView<T> baseMusicListView = this.LIZ;
                MusicBuzModel musicBuzModelLJI2 = baseMusicListView.LJI(i);
                if (musicBuzModelLJI2 != null) {
                    String str = "";
                    if (baseMusicListView.getCurrentIndex() == baseMusicListView.getNextPlayIndex() && baseMusicListView.getCurrentIndex() == i) {
                        if (VolumeAdjustmentOpt.LIZ() && !musicBuzModelLJI2.isGenericTemplateMusic() && (musicBuzModelLJI = baseMusicListView.LJI(0)) != null && musicBuzModelLJI.isGenericTemplateMusic()) {
                            baseMusicListView.LJFF(0, musicBuzModelLJI);
                            return;
                        }
                        if (!C2381809Ev.LIZ(baseMusicListView.q)) {
                            return;
                        }
                        MusicBuzModel musicBuzModelLJI3 = baseMusicListView.LJI(i);
                        if (musicBuzModelLJI3 != null && (music2 = musicBuzModelLJI3.getMusic()) != null && (mid2 = music2.getMid()) != null) {
                            str = mid2;
                        }
                        if (!baseMusicListView.getMusicPanelListConfig().LJIILL()) {
                            baseMusicListView.getMusicPanelListConfig().LJIILJJIL(str, baseMusicListView.getTabName(), false);
                            return;
                        }
                        baseMusicListView.getMusicPanelListConfig().LJIILJJIL(str, baseMusicListView.getTabName(), true);
                        RecyclerView recyclerView = baseMusicListView.b;
                        if (recyclerView != null && (layoutManager = recyclerView.getLayoutManager()) != null && (viewFindViewByPosition = layoutManager.findViewByPosition(i)) != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(baseMusicListView.getContext().getResources().getString(R.string.__res_0x7f1123ab));
                            MusicBuzModel musicBuzModelLJI4 = baseMusicListView.LJI(i);
                            if (musicBuzModelLJI4 != null && (music = musicBuzModelLJI4.getMusic()) != null) {
                                musicName = music.getMusicName();
                            } else {
                                musicName = null;
                            }
                            sb.append(musicName);
                            C1473905j4.LIZ(viewFindViewByPosition, StringBuilderCache.release(sb));
                        }
                        C1DTC musicContentViewListener = baseMusicListView.getMusicContentViewListener();
                        if (musicContentViewListener != null) {
                            musicContentViewListener.LIZJ(null);
                        }
                        C1DTM adapter = baseMusicListView.getAdapter();
                        if (adapter != null) {
                            adapter.LLLLLLLLL(-1, false);
                        }
                        C1DTM adapter2 = baseMusicListView.getAdapter();
                        if (adapter2 != null) {
                            adapter2.LLLLLLL(-1, false);
                        }
                        InterfaceC2260471DSw interfaceC2260471DSw = baseMusicListView.u;
                        if (interfaceC2260471DSw == null) {
                            return;
                        }
                        interfaceC2260471DSw.LJIIL(baseMusicListView.getCurrentMusicSelectTab(), null, null);
                        return;
                    }
                    C1DTC musicContentViewListener2 = baseMusicListView.getMusicContentViewListener();
                    if (musicContentViewListener2 != null) {
                        musicContentViewListener2.LIZ(baseMusicListView.getCurrentMusicSelectTab());
                    }
                    C1DU3 c1du3 = baseMusicListView.f11405t;
                    if (c1du3 != null) {
                        Integer numLIZ = baseMusicListView.getAiChooseMusicManager().LJIILIIL().LIZ();
                        if (numLIZ != null) {
                            iIntValue2 = numLIZ.intValue();
                        } else {
                            iIntValue2 = 0;
                        }
                        c1du3.LLII(musicBuzModelLJI2, i, iIntValue2, baseMusicListView.getTabName());
                    }
                    boolean zLJFF = baseMusicListView.LJFF(i, musicBuzModelLJI2);
                    Music music3 = musicBuzModelLJI2.getMusic();
                    if (music3 != null && (mid = music3.getMid()) != null) {
                        str = mid;
                    }
                    MusicEditMobParams musicEditMobParams = baseMusicListView.w;
                    Integer numLIZ2 = baseMusicListView.getAiChooseMusicManager().LJIILIIL().LIZ();
                    if (numLIZ2 != null) {
                        iIntValue = numLIZ2.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    String tabName = baseMusicListView.getTabName();
                    String musicSelectFrom = baseMusicListView.getMusicSelectFrom();
                    musicBuzModelLJI2.getPresenterDuration();
                    musicBuzModelLJI2.getMusic();
                    Music music4 = musicBuzModelLJI2.getMusic();
                    if (music4 != null) {
                        music4.getPreviewStartTime();
                    }
                    boolean zBooleanValue = ((Boolean) C639020OvB.LIZ(null).getFirst()).booleanValue();
                    musicBuzModelLJI2.getPresenterDuration();
                    musicBuzModelLJI2.getMusic();
                    Music music5 = musicBuzModelLJI2.getMusic();
                    if (music5 != null) {
                        music5.getPreviewStartTime();
                    }
                    C1DSB.LJI(musicEditMobParams, str, iIntValue, i, tabName, zLJFF, musicSelectFrom, zBooleanValue, (Double) C639020OvB.LIZ(null).getSecond(), Boolean.valueOf(baseMusicListView.LJIIIZ(musicBuzModelLJI2.getMusic())));
                    if (!musicBuzModelLJI2.isMvThemeMusic()) {
                        return;
                    }
                    baseMusicListView.LIZIZ(false);
                }
            }

            @Override // X.C08NG
            public final void LJFF(int i, Point pressPoint, View view) {
                MusicBuzModel.MusicType musicType;
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(pressPoint, "pressPoint");
                MusicBuzModel musicBuzModelLLLLLLJ = this.LIZ.getAdapter().LLLLLLJ(i);
                if (musicBuzModelLLLLLLJ != null) {
                    musicType = musicBuzModelLLLLLLJ.getMusicType();
                } else {
                    musicType = null;
                }
                if (musicType == MusicBuzModel.MusicType.LOCAL) {
                    return;
                }
                this.LIZ.LJIILIIL(i, pressPoint, view);
                C559490LqC.LIZIZ(30L);
            }
        };
    }

    public final T getAdapter() {
        T t2 = this.a;
        if (t2 != null) {
            return t2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("adapter");
        return null;
    }

    public final IAIChooseMusicManager getAiChooseMusicManager() {
        return (IAIChooseMusicManager) this.v.getValue();
    }

    @Override // X.InterfaceC2260521DTb
    public int getCurrentIndex() {
        C1DTM adapter = getAdapter();
        if (adapter != null) {
            return adapter.q;
        }
        return -1;
    }

    public final MusicBuzModel getCurrentMusic() {
        C1DTM adapter = getAdapter();
        if (adapter != null) {
            return adapter.LLLLLJLJLL();
        }
        return null;
    }

    public final MusicBuzModel getCurrentSelectMusic() {
        C1DTC musicContentViewListener = getMusicContentViewListener();
        if (musicContentViewListener != null) {
            return musicContentViewListener.LJI();
        }
        return null;
    }

    public final MusicBuzModel getModel() {
        C1DTM adapter = getAdapter();
        if (adapter != null) {
            return adapter.LLLLLJLJLL();
        }
        return null;
    }

    public final InterfaceC2199501Avx getMusicDownloadPlayHelper() {
        InterfaceC2199501Avx interfaceC2199501Avx = this.i;
        if (interfaceC2199501Avx != null) {
            return interfaceC2199501Avx;
        }
        Intrinsics.throwUninitializedPropertyAccessException("musicDownloadPlayHelper");
        return null;
    }

    public final int getMusicLyricsStatus() {
        C1DTC musicContentViewListener = getMusicContentViewListener();
        if (musicContentViewListener != null) {
            return musicContentViewListener.LIZLLL();
        }
        return 0;
    }

    public final InterfaceC2260511DTa getMusicPanelListConfig() {
        InterfaceC2260511DTa interfaceC2260511DTa = this.g;
        if (interfaceC2260511DTa != null) {
            return interfaceC2260511DTa;
        }
        Intrinsics.throwUninitializedPropertyAccessException("musicPanelListConfig");
        return null;
    }

    public final int getMusicStickerStatus() {
        C1DTC musicContentViewListener = getMusicContentViewListener();
        if (musicContentViewListener != null) {
            return musicContentViewListener.LJ();
        }
        return 0;
    }

    public final int getNextPlayIndex() {
        C1DTM adapter = getAdapter();
        if (adapter != null) {
            return adapter.r;
        }
        return -1;
    }

    public final MusicBuzModel getNextPlayMusic() {
        List<T> list;
        C1DTM adapter = getAdapter();
        if (adapter == null || (list = adapter.i) == 0) {
            return null;
        }
        return (MusicBuzModel) CollectionsKt___CollectionsKt.getOrNull(list, adapter.r);
    }

    public final String getMusicSelectFrom() {
        int i = this.y;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return "";
                    }
                    if (this.h) {
                        return "edit_page_recent";
                    }
                    return "shoot_page_recent";
                }
                if (this.h) {
                    return "edit_page_recommend_favourite";
                }
                return "shoot_page_recommend_favourite";
            }
            if (this.h) {
                return "edit_page_hot";
            }
            return "shoot_page_hot";
        }
        if (this.h) {
            return "edit_page_recommend";
        }
        return "shoot_page_recommend";
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0050 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() {
        /*
            r6 = this;
            androidx.recyclerview.widget.RecyclerView r0 = r6.b
            r3 = 0
            if (r0 == 0) goto L58
            androidx.recyclerview.widget.RecyclerView$LayoutManager r1 = r0.getLayoutManager()
        L9:
            java.lang.String r0 = "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            androidx.recyclerview.widget.LinearLayoutManager r1 = (androidx.recyclerview.widget.LinearLayoutManager) r1
            int r5 = r1.findFirstCompletelyVisibleItemPosition()
            int r2 = r1.findLastCompletelyVisibleItemPosition()
            com.ss.android.ugc.aweme.music.new_model.MusicBuzModel r0 = r6.d
            if (r0 == 0) goto L26
            com.ss.android.ugc.aweme.music.model.Music r0 = r0.getMusic()
            if (r0 == 0) goto L26
            java.lang.String r3 = r0.getMid()
        L26:
            X.1DTM r0 = r6.getAdapter()
            int r1 = r0.LLLLLL(r3)
            com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService r0 = com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt.LIZ()
            X.1DRW r0 = r0.LJIIIIZZ()
            boolean r0 = r0.LIZIZ()
            r4 = 0
            if (r0 == 0) goto L51
            if (r5 > r1) goto L51
            if (r1 > r2) goto L51
            com.ss.android.ugc.aweme.music.new_model.MusicBuzModel r3 = r6.d
            if (r3 != 0) goto L49
            com.ss.android.ugc.aweme.music.new_model.MusicBuzModel r3 = r6.LJI(r1)
        L49:
            if (r5 > r1) goto L4e
            if (r1 > r2) goto L4e
            r5 = r1
        L4e:
            if (r3 != 0) goto L5a
            return
        L51:
            com.ss.android.ugc.aweme.music.new_model.MusicBuzModel r3 = r6.LJI(r5)
            if (r0 == 0) goto L4e
            goto L49
        L58:
            r1 = r3
            goto L9
        L5a:
            X.1DU3 r2 = r6.f11405t
            if (r2 == 0) goto L77
            com.ss.android.ugc.aweme.music.aimusic.IAIChooseMusicManager r0 = r6.getAiChooseMusicManager()
            X.1DRK r0 = r0.LJIILIIL()
            java.lang.Integer r0 = r0.LIZ()
            if (r0 == 0) goto L84
            int r1 = r0.intValue()
        L70:
            java.lang.String r0 = r6.getTabName()
            r2.LLII(r3, r5, r1, r0)
        L77:
            r6.LJFF(r5, r3)
            boolean r0 = r3.isMvThemeMusic()
            if (r0 == 0) goto L83
            r6.LIZIZ(r4)
        L83:
            return
        L84:
            r1 = 0
            goto L70
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.BaseMusicListView.LIZLLL():void");
    }

    public final void setBanMusicId(String str) {
        this.r = str;
    }

    public final void setDuration(long j) {
        this.f = j;
    }

    @Override // X.InterfaceC2260521DTb
    public void setEnableImageBeat(boolean z) {
        this.e = z;
    }

    public final void setForceUseDownloader(boolean z) {
        this.j = z;
    }

    public final void setFromEdit(boolean z) {
        this.h = z;
    }

    public final void setMOnMusicPanelListClickListener(InterfaceC2260471DSw interfaceC2260471DSw) {
        this.u = interfaceC2260471DSw;
    }

    public final void setMRvwMusicContainer(RecyclerView recyclerView) {
        this.b = recyclerView;
    }

    public final void setMusicContentViewListener(C1DTC c1dtc) {
        this.c = c1dtc;
    }

    public final void setMusicExtraMobParams(Map<String, String> map) {
        this.x = map;
    }

    public final void setMusicItemListener(C1DU3 c1du3) {
        this.f11405t = c1du3;
    }

    public final void setOnMusicPanelListClickListener(InterfaceC2260471DSw interfaceC2260471DSw) {
        this.u = interfaceC2260471DSw;
    }

    public final void setPreloaded(boolean z) {
        this.p = z;
    }

    public final void setShouldSelectedMusicInsetIntoRec(boolean z) {
        this.s = z;
    }

    @Override // X.InterfaceC2260521DTb
    public void setVideoDuration(long j) {
        this.f = j;
    }

    public final void setAdapter(T t2) {
        Intrinsics.checkNotNullParameter(t2, "<set-?>");
        this.a = t2;
    }

    public final void setMMusicEditMobParams(MusicEditMobParams musicEditMobParams) {
        Intrinsics.checkNotNullParameter(musicEditMobParams, "<set-?>");
        this.w = musicEditMobParams;
    }

    public final void setMusicDownloadPlayHelper(InterfaceC2199501Avx interfaceC2199501Avx) {
        Intrinsics.checkNotNullParameter(interfaceC2199501Avx, "<set-?>");
        this.i = interfaceC2199501Avx;
    }

    public void setMusicEditMobParams(MusicEditMobParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.w = params;
    }

    public final void setMusicPanelListConfig(InterfaceC2260511DTa interfaceC2260511DTa) {
        Intrinsics.checkNotNullParameter(interfaceC2260511DTa, "<set-?>");
        this.g = interfaceC2260511DTa;
    }

    @Override // X.InterfaceC2260521DTb
    public void setMvThemeMusicIds(List<String> musicIds) {
        Intrinsics.checkNotNullParameter(musicIds, "musicIds");
        this.q = musicIds;
    }

    public final MusicBuzModel LJI(int i) {
        C1DTM adapter = getAdapter();
        if (adapter != null) {
            return adapter.LLLLLLJ(i);
        }
        return null;
    }

    public final void setCurrentSelectMusic(MusicBuzModel musicBuzModel) {
        C1DTC musicContentViewListener = getMusicContentViewListener();
        if (musicContentViewListener != null) {
            musicContentViewListener.LIZJ(musicBuzModel);
        }
    }

    @Override // X.InterfaceC2260521DTb
    public final void LIZ(int i) {
        getAdapter().getClass();
        int i2 = getAdapter().q;
        if (i2 >= 0) {
            getAdapter().notifyItemChanged(i2);
        }
    }

    @Override // X.InterfaceC2260521DTb
    public final void LIZIZ(boolean z) {
        C1DTM adapter = getAdapter();
        if (adapter != null) {
            adapter.s = z;
            int itemCount = adapter.getItemCount();
            int i = adapter.q;
            if (i >= 0 && i < itemCount) {
                adapter.notifyItemChanged(i);
            }
        }
    }

    @Override // X.InterfaceC2260521DTb
    public final void LIZJ(int i) {
        int i2;
        C1DTM adapter;
        C1DTM adapter2 = getAdapter();
        if (adapter2 != null) {
            adapter2.k = i;
        }
        C1DTM adapter3 = getAdapter();
        if (adapter3 != null && (i2 = adapter3.q) >= 0 && (adapter = getAdapter()) != null) {
            adapter.notifyItemChanged(i2);
        }
    }

    public final void LJ(boolean z) {
        C1DTM adapter = getAdapter();
        if (adapter != null) {
            adapter.LLLLLILLIL();
            if (z) {
                int iLIZ = C2259101DNp.LIZ(adapter.i, getCurrentSelectMusic());
                adapter.q = iLIZ;
                adapter.LLLLLLL(iLIZ, false);
            }
        }
    }

    public final boolean LJIIIZ(Music music) {
        String extra;
        if (music == null || (extra = music.getExtra()) == null) {
            return false;
        }
        return new JSONObject(extra).optBoolean("from_replace_similar", false);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.uip.pa.lis.tab3.BaseMusicListView", "com_ss_android_ugc_aweme_music_uipack_panel_list_tabs_BaseMusicListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setupConfigData(C1DTO configData) {
        Intrinsics.checkNotNullParameter(configData, "configData");
        this.r = configData.LJFF;
        this.f = configData.LJI;
        this.h = configData.LJ;
        this.x = configData.LJIIIIZZ;
        this.e = configData.LJIIJJI;
        this.y = configData.LJIILIIL;
        setMusicItemListener(configData.LIZ);
        setOnMusicPanelListClickListener(configData.LIZIZ);
        setMusicContentViewListener(configData.LIZJ);
        setMusicEditMobParams(configData.LJII);
        this.z = configData.LJIILL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseMusicListView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = IMusicExternalServiceKt.LIZ().LJIIIZ().LJ();
        this.l = 3;
        this.n = -1L;
        this.q = new ArrayList();
        this.v = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(393));
        this.w = new MusicEditMobParams.Builder().LIZ();
        this.y = -1;
    }

    public final void LJII(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(getContainerLayoutId(), this);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, getRecyclerViewLayoutId());
        this.b = recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
        }
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(mo945getAdapter());
        }
        C1DTM adapter = getAdapter();
        MusicEditMobParams musicEditMobParams = this.w;
        adapter.getClass();
        Intrinsics.checkNotNullParameter(musicEditMobParams, "<set-?>");
        adapter.n = musicEditMobParams;
        RecyclerView recyclerView3 = this.b;
        if (recyclerView3 != null) {
            recyclerView3.setItemAnimator(null);
        }
        this.n = System.currentTimeMillis();
        LJIIL(this);
    }

    public final boolean LJIIIIZZ(MusicBuzModel musicBuzModel) {
        String strLIZJ;
        UrlModel playUrl;
        Music music;
        UrlModel playUrl2;
        if (VolumeAdjustmentOpt.LIZ() && musicBuzModel != null && musicBuzModel.isGenericTemplateMusic()) {
            return true;
        }
        if (IMusicExternalServiceKt.LIZ().LJIIIIZZ().LIZIZ() && musicBuzModel != null && musicBuzModel.isAdvEditorMusic()) {
            return true;
        }
        if (!getMusicPanelListConfig().LJIIL()) {
            return false;
        }
        InterfaceC2259851DQm interfaceC2259851DQmLJ = IMusicExternalServiceKt.LIZ().LJ();
        String strLIZIZ = null;
        if (interfaceC2259851DQmLJ != null) {
            if (musicBuzModel != null && (music = musicBuzModel.getMusic()) != null && (playUrl2 = music.getPlayUrl()) != null) {
                strLIZJ = C2259911DQs.LIZJ(playUrl2);
            } else {
                strLIZJ = null;
                if (musicBuzModel != null) {
                }
                strLIZIZ = interfaceC2259851DQmLJ.LIZIZ(strLIZJ, strLIZIZ);
            }
            Music music2 = musicBuzModel.getMusic();
            if (music2 != null && (playUrl = music2.getPlayUrl()) != null) {
                strLIZIZ = playUrl.getUrlKey();
            }
            strLIZIZ = interfaceC2259851DQmLJ.LIZIZ(strLIZJ, strLIZIZ);
        }
        if (!StringExtKt.isNotNullOrEmpty(strLIZIZ)) {
            return false;
        }
        return true;
    }

    public final void LJIIJ(final String str, final MusicBuzModel musicBuzModel) {
        String mid;
        Music music;
        Music music2;
        MusicBuzModel nextPlayMusic = getNextPlayMusic();
        String mid2 = null;
        if (nextPlayMusic != null && (music2 = nextPlayMusic.getMusic()) != null) {
            mid = music2.getMid();
        } else {
            mid = null;
        }
        if (musicBuzModel != null && (music = musicBuzModel.getMusic()) != null) {
            mid2 = music.getMid();
        }
        if (!Intrinsics.areEqual(mid, mid2)) {
            return;
        }
        if (this.p) {
            long jCurrentTimeMillis = 500 - (System.currentTimeMillis() - this.n);
            if (jCurrentTimeMillis > 0) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "BaseMusicListView_notifyDownloadSuccessToOuter");
                transmitHandler.postDelayed(new Runnable(this) { // from class: X.1DTp
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ BaseMusicListView<T> a;

                    {
                        this.a = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJIIJ(str, musicBuzModel);
                    }
                }, jCurrentTimeMillis);
                this.p = false;
                return;
            }
        }
        InterfaceC2260471DSw interfaceC2260471DSw = this.u;
        if (interfaceC2260471DSw != null) {
            interfaceC2260471DSw.LJIIL(getCurrentMusicSelectTab(), musicBuzModel, str);
        }
        C1DTM adapter = getAdapter();
        if (adapter != null) {
            adapter.LLLLLJIL();
        }
        int nextPlayIndex = getNextPlayIndex();
        C1DTM adapter2 = getAdapter();
        if (adapter2 != null) {
            adapter2.LLLLLLLLL(nextPlayIndex, false);
        }
        C1DTC musicContentViewListener = getMusicContentViewListener();
        if (musicContentViewListener != null) {
            musicContentViewListener.LJII(getCurrentMusicSelectTab());
        }
        if (musicBuzModel != null && musicBuzModel.isMvThemeMusic()) {
            LIZIZ(true);
        }
        this.d = musicBuzModel;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x009e A[PHI: r1
      0x009e: PHI (r1v6 java.lang.String) = (r1v5 java.lang.String), (r1v8 java.lang.String), (r1v8 java.lang.String) binds: [B:49:0x009b, B:28:0x0055, B:30:0x005b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJFF(int r14, final com.ss.android.ugc.aweme.music.new_model.MusicBuzModel r15) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.BaseMusicListView.LJFF(int, com.ss.android.ugc.aweme.music.new_model.MusicBuzModel):boolean");
    }

    public final void LJIIJJI(String str, MusicBuzModel musicBuzModel) {
        String mid;
        int iIntValue;
        boolean z;
        String mid2;
        String mid3;
        String strLIZJ;
        Music music;
        UrlModel playUrl;
        Music music2;
        Music music3;
        boolean z2;
        Music music4;
        String str2;
        RecyclerView.LayoutManager layoutManager;
        View viewFindViewByPosition;
        String musicName;
        Music music5;
        Music music6;
        if (musicBuzModel != null) {
            musicBuzModel.setLocalPath(str);
        }
        C1DTC musicContentViewListener = getMusicContentViewListener();
        if (musicContentViewListener != null) {
            musicContentViewListener.LIZJ(musicBuzModel);
        }
        this.s = true;
        Music music7 = null;
        if (musicBuzModel != null && (music6 = musicBuzModel.getMusic()) != null) {
            mid = music6.getMid();
        } else {
            mid = null;
        }
        Integer numLIZ = getAiChooseMusicManager().LJIILIIL().LIZ();
        if (numLIZ != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = 0;
        }
        LJIIJ(str, musicBuzModel);
        int currentIndex = getCurrentIndex();
        RecyclerView recyclerView = this.b;
        if (recyclerView != null && (layoutManager = recyclerView.getLayoutManager()) != null && (viewFindViewByPosition = layoutManager.findViewByPosition(currentIndex)) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getContext().getResources().getString(R.string.__res_0x7f11239a));
            MusicBuzModel currentMusic = getCurrentMusic();
            if (currentMusic != null && (music5 = currentMusic.getMusic()) != null) {
                musicName = music5.getMusicName();
            } else {
                musicName = null;
            }
            sb.append(musicName);
            C1473905j4.LIZ(viewFindViewByPosition, StringBuilderCache.release(sb));
        }
        String tabName = getTabName();
        String musicSelectFrom = getMusicSelectFrom();
        boolean z3 = this.o;
        InterfaceC2260471DSw interfaceC2260471DSw = this.u;
        if (interfaceC2260471DSw != null) {
            if (this.y == 0) {
                str2 = "recommend";
            } else {
                str2 = "recommend_favourite";
            }
            interfaceC2260471DSw.LJIJJ(musicBuzModel, str2, z3, false, false);
        }
        InterfaceC2260471DSw interfaceC2260471DSw2 = this.u;
        if (interfaceC2260471DSw2 != null) {
            if (musicBuzModel != null && (music4 = musicBuzModel.getMusic()) != null && music4.getLrcUrl() != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            interfaceC2260471DSw2.LJJJIL(z2, this.o);
        }
        if (str != null && StringsKt__StringsJVMKt.startsWith$default(str, "http", false, 2, null)) {
            z = true;
        } else {
            z = false;
        }
        String str3 = this.k;
        if (str3 != null) {
            if (musicBuzModel != null && (music3 = musicBuzModel.getMusic()) != null) {
                mid2 = music3.getMid();
            } else {
                mid2 = null;
            }
            if (str3.equals(mid2) && !z) {
                MusicEditMobParams musicEditMobParams = this.w;
                long j = this.f11404m;
                if (musicBuzModel != null && (music2 = musicBuzModel.getMusic()) != null) {
                    mid3 = music2.getMid();
                } else {
                    mid3 = null;
                }
                String strValueOf = String.valueOf(mid3);
                if (musicBuzModel != null && (music = musicBuzModel.getMusic()) != null && (playUrl = music.getPlayUrl()) != null) {
                    strLIZJ = C2259911DQs.LIZJ(playUrl);
                } else {
                    strLIZJ = null;
                }
                C1DSB.LJ(musicEditMobParams, j, true, false, strValueOf, String.valueOf(strLIZJ));
            }
        }
        if (!this.z) {
            MusicEditMobParams musicEditMobParams2 = this.w;
            if (musicBuzModel != null) {
                musicBuzModel.getPresenterDuration();
                musicBuzModel.getMusic();
                Music music8 = musicBuzModel.getMusic();
                if (music8 != null) {
                    music8.getPreviewStartTime();
                }
            }
            boolean zBooleanValue = ((Boolean) C639020OvB.LIZ(null).getFirst()).booleanValue();
            if (musicBuzModel != null) {
                musicBuzModel.getPresenterDuration();
                musicBuzModel.getMusic();
                Music music9 = musicBuzModel.getMusic();
                if (music9 != null) {
                    music9.getPreviewStartTime();
                }
            }
            Double d = (Double) C639020OvB.LIZ(null).getSecond();
            if (musicBuzModel != null) {
                music7 = musicBuzModel.getMusic();
            }
            C1DSB.LJII(musicEditMobParams2, mid, iIntValue, currentIndex, tabName, musicSelectFrom, zBooleanValue, d, Boolean.valueOf(LJIIIZ(music7)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseMusicListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = IMusicExternalServiceKt.LIZ().LJIIIZ().LJ();
        this.l = 3;
        this.n = -1L;
        this.q = new ArrayList();
        this.v = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(393));
        this.w = new MusicEditMobParams.Builder().LIZ();
        this.y = -1;
    }
}
