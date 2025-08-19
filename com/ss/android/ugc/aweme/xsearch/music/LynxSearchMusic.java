package com.ss.android.ugc.aweme.xsearch.music;

import X.C0YAO;
import X.C2193291Alw;
import X.C2194521Anv;
import X.C2194581Ao1;
import X.C2281071EAc;
import X.InterfaceC2188361Adz;
import X.InterfaceC2195991AqI;
import X.InterfaceC873960YAd;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.base.utils.NativeProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.internal.LinkedTreeMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.CollectStatus;
import com.ss.android.ugc.aweme.external.DspParam;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.external.PageParam;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController;
import com.ss.android.ugc.aweme.musiclist.MusicListContext;
import com.ss.android.ugc.aweme.musiclist.PlaybackStatus;
import com.ss.android.ugc.aweme.search.detail.SearchJumpDetailTools;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.AFLambdaS408S0000000_49;
import kotlin.jvm.internal.ALambdaS220S1100000_46;
import kotlin.jvm.internal.ALambdaS951S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt___StringsKt;
import org.json.JSONException;

/* loaded from: classes42.dex */
public final class LynxSearchMusic extends LynxUI<SearchMusicForLynx> implements InterfaceC873960YAd {
    public static final Lazy<Set<String>> a = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(561));

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void destroy() {
        super.destroy();
        ((SearchMusicForLynx) this.mView).getMusicListPlayerController().detach();
    }

    @LynxUIMethod
    public final void pause() {
        SearchMusicForLynx searchMusicForLynx = (SearchMusicForLynx) this.mView;
        searchMusicForLynx.getMusicListPlayerController().pause();
        searchMusicForLynx.p = true;
    }

    public LynxSearchMusic(LynxContext lynxContext) {
        super(lynxContext);
    }

    @Override // X.InterfaceC873960YAd
    public final void tryBindSessionIdFromParent(LynxContext lynxContext) {
        C0YAO.LIZ(this, lynxContext);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public final View createView(Context context) {
        Intrinsics.checkNotNull(context);
        SearchMusicForLynx searchMusicForLynx = new SearchMusicForLynx(context);
        searchMusicForLynx.setEventChangeListener(new ALambdaS951S0100000_14(this, 69));
        return searchMusicForLynx;
    }

    @LynxUIMethod
    public final void seek(ReadableMap params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ((SearchMusicForLynx) this.mView).getMusicListPlayerController().LIZIZ(params.getLong("time"), null);
    }

    @LynxProp(name = "logextra")
    public final void setLogExtra(ReadableMap readableMap) throws JSONException {
        if (readableMap != null) {
            SearchMusicForLynx searchMusicForLynx = (SearchMusicForLynx) this.mView;
            HashMap<String, Object> hashMap = readableMap.toHashMap();
            Intrinsics.checkNotNullExpressionValue(hashMap, "toHashMap(...)");
            searchMusicForLynx.setLogExtra(hashMap);
        }
    }

    @LynxUIMethod
    public final void changebackgroundcolor(ReadableMap params) {
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            SearchBackgroundConfig searchBackgroundConfig = (SearchBackgroundConfig) GsonUtil.getGson().fromJson(FormatExtensionKtKt.toJSONString(params.getMap("config")), SearchBackgroundConfig.class);
            SearchMusicForLynx searchMusicForLynx = (SearchMusicForLynx) this.mView;
            Intrinsics.checkNotNull(searchBackgroundConfig);
            searchMusicForLynx.LIZ(searchBackgroundConfig);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.mu.lyn48", "cha27", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @LynxUIMethod
    public final void loadlyrics(ReadableMap params) {
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            Music music = (Music) GsonUtil.getGson().fromJson(FormatExtensionKtKt.toJSONString(params.getMap("music")), Music.class);
            SearchMusicForLynx searchMusicForLynx = (SearchMusicForLynx) this.mView;
            Intrinsics.checkNotNull(music);
            searchMusicForLynx.LIZIZ(music);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.mu.lyn48", "loa12", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC873960YAd
    @LynxProp(name = "sessionid")
    public void setSessionId(String str) {
        if (str != null && str.length() != 0) {
            C2281071EAc.LIZIZ(AFLambdaS408S0000000_49.get$arr$(57), String.valueOf(System.identityHashCode(this.mView)), new ALambdaS220S1100000_46(this, str, 9));
        }
    }

    @LynxUIMethod
    public final void play(ReadableMap params) {
        String strTake;
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            ReadableMap map = params.getMap("music");
            if (map == null) {
                SearchMusicForLynx searchMusicForLynx = (SearchMusicForLynx) this.mView;
                if (searchMusicForLynx.getMusicListPlayerController().LJIILL() == PlaybackStatus.PAUSE) {
                    searchMusicForLynx.getMusicListPlayerController().resume();
                    searchMusicForLynx.p = false;
                    return;
                }
                return;
            }
            MDMediaStruct mDMediaStruct = (MDMediaStruct) GsonUtil.getGson().fromJson(FormatExtensionKtKt.toJSONString(map), MDMediaStruct.class);
            String mediaType = mDMediaStruct.getMediaType();
            if (mediaType != null) {
                strTake = StringsKt___StringsKt.take(mediaType, 1);
            } else {
                strTake = null;
            }
            mDMediaStruct.setMediaType(strTake);
            SearchMusicForLynx searchMusicForLynx2 = (SearchMusicForLynx) this.mView;
            Intrinsics.checkNotNull(mDMediaStruct);
            searchMusicForLynx2.LIZLLL(mDMediaStruct);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.mu.lyn48", "pl", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @LynxUIMethod
    public final void changecollectionstatus(ReadableMap params) {
        C2194521Anv c2194521Anv;
        String id;
        Intrinsics.checkNotNullParameter(params, "params");
        String string = params.getString("music_id", "");
        String string2 = params.getString("new_collect_stat", "");
        String string3 = params.getString("index", "");
        Intrinsics.checkNotNull(string);
        if (string.length() > 0) {
            Intrinsics.checkNotNull(string2);
            if (string2.length() > 0) {
                Intrinsics.checkNotNull(string3);
                if (string3.length() > 0) {
                    boolean zAreEqual = Intrinsics.areEqual(string2, ProfileManager.VERSION);
                    SearchMusicForLynx searchMusicForLynx = (SearchMusicForLynx) this.mView;
                    searchMusicForLynx.getClass();
                    MDMediaStruct mDMediaStruct = searchMusicForLynx.n;
                    String id2 = null;
                    if (mDMediaStruct != null) {
                        id2 = mDMediaStruct.getId();
                    }
                    if (Intrinsics.areEqual(id2, string)) {
                        C2194581Ao1 current = searchMusicForLynx.getMusicListPlayerController().getCurrent();
                        if ((current instanceof C2194521Anv) && (c2194521Anv = (C2194521Anv) current) != null) {
                            CollectStatus collectStatus = c2194521Anv.LJIILJJIL;
                            MDMediaStruct mDMediaStruct2 = searchMusicForLynx.n;
                            if (mDMediaStruct2 != null && (id = mDMediaStruct2.getId()) != null && Intrinsics.areEqual(id, c2194521Anv.LJFF)) {
                                if (zAreEqual) {
                                    if (collectStatus == CollectStatus.UNCOLLECTED) {
                                        c2194521Anv.LJIILJJIL = CollectStatus.COLLECTED;
                                    }
                                } else {
                                    if (collectStatus != CollectStatus.COLLECTED) {
                                        return;
                                    }
                                    c2194521Anv.LJIILJJIL = CollectStatus.UNCOLLECTED;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @LynxUIMethod
    public final void loadmorecomplete(ReadableMap params) {
        Context context;
        LinkedTreeMap linkedTreeMap;
        ArrayList arrayList;
        String strTake;
        Intrinsics.checkNotNullParameter(params, "params");
        String string = params.getString("media_list_key", "");
        Intrinsics.checkNotNull(string);
        if (string.length() == 0) {
            return;
        }
        LynxContext lynxContext = this.mContext;
        if (lynxContext != null) {
            context = lynxContext.getContext();
        } else {
            context = null;
        }
        if ((context instanceof FragmentActivity) && context != null) {
            Object storageItem = NativeProviderFactory.providerNativeStorage(context).getStorageItem(string);
            if ((storageItem instanceof LinkedTreeMap) && (linkedTreeMap = (LinkedTreeMap) storageItem) != null && (arrayList = (ArrayList) linkedTreeMap.get("media_list")) != null) {
                ArrayList mediaList = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    MDMediaStruct mDMediaStruct = (MDMediaStruct) GsonUtil.fromJson(FormatExtensionKtKt.toJSONString(it.next()), MDMediaStruct.class);
                    String mediaType = mDMediaStruct.getMediaType();
                    if (mediaType != null) {
                        strTake = StringsKt___StringsKt.take(mediaType, 1);
                    } else {
                        strTake = null;
                    }
                    mDMediaStruct.setMediaType(strTake);
                    mediaList.add(mDMediaStruct);
                }
                SearchMusicForLynx searchMusicForLynx = (SearchMusicForLynx) this.mView;
                searchMusicForLynx.getClass();
                Intrinsics.checkNotNullParameter(mediaList, "mediaList");
                IMusicListPlayerController.DefaultImpls.updatePlaylist$default(searchMusicForLynx.getMusicListPlayerController(), mediaList, null, searchMusicForLynx.getMusicListPlayerController().getCurrent(), null, null, 24, null);
                MDMediaStruct mDMediaStruct2 = (MDMediaStruct) CollectionsKt___CollectionsKt.firstOrNull((List) mediaList);
                if (mDMediaStruct2 != null) {
                    searchMusicForLynx.LIZLLL(mDMediaStruct2);
                }
            }
        }
    }

    @LynxUIMethod
    public final void opensearchmusicdetail(ReadableMap params) {
        Intrinsics.checkNotNullParameter(params, "params");
        params.getString("media_list_key", "");
        LynxContext lynxContext = this.mContext;
        Context context = null;
        if (lynxContext != null) {
            context = lynxContext.getContext();
        }
        if ((context instanceof FragmentActivity) && context != null) {
            ((SearchMusicForLynx) this.mView).setGotoPlayPage(true);
            MobParam mobParam = new MobParam();
            mobParam.buildPageName("music_songlist");
            mobParam.buildEnterFrom("general_search");
            mobParam.buildEnterMethod("music_songlist");
            mobParam.buildQueueName("music_songlist");
            PageParam pageParam = new PageParam();
            pageParam.buildPageTitle("音乐");
            pageParam.buildEnableShoot(MusicListContext.LIZJ().LIZ());
            pageParam.buildEnablePreload(false);
            pageParam.buildReleaseWhenExit(false);
            DspParam.CREATOR.getClass();
            C2193291Alw c2193291Alw = new C2193291Alw();
            c2193291Alw.LIZ(mobParam);
            c2193291Alw.LIZIZ(pageParam);
            DspParam dspParam = new DspParam(c2193291Alw);
            SearchJumpDetailTools searchJumpDetailTools = SearchJumpDetailTools.LIZ;
            String nameSpace = ((SearchMusicForLynx) this.mView).getNameSpace();
            T mView = this.mView;
            Intrinsics.checkNotNullExpressionValue(mView, "mView");
            T mView2 = this.mView;
            Intrinsics.checkNotNullExpressionValue(mView2, "mView");
            searchJumpDetailTools.getClass();
            SearchJumpDetailTools.LJIIIIZZ(context, nameSpace, (InterfaceC2195991AqI) mView, (InterfaceC2188361Adz) mView2, dspParam);
        }
    }
}
