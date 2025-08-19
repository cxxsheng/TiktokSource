package com.ss.android.ugc.aweme.homepage.tab.data.defaultdata.impl.defaultimpl;

import X.C1BNT;
import X.C1BOF;
import X.C1BOV;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.homepage.multitabs.utils.MultiTabChangeEvent;
import com.ss.android.ugc.aweme.homepage.tab.ab.HomePageTabDefaultDataChangeExp;
import com.ss.android.ugc.aweme.homepage.tab.data.defaultdata.IDefaultHomeDataFactory;
import com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.experiment.PadSupportFilterTabExperiment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class DefaultHomeDataFactoryDefaultImpl implements IDefaultHomeDataFactory {
    public static volatile DefaultHomeDataFactoryDefaultImpl LIZ;

    public static DefaultHomeDataFactoryDefaultImpl LIZ() {
        if (LIZ == null) {
            synchronized (DefaultHomeDataFactoryDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new DefaultHomeDataFactoryDefaultImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.data.defaultdata.IDefaultHomeDataFactory
    public final C1BOF getDefaultConfig() {
        return new C1BOF() { // from class: X.1BNW
            @Override // X.C1BOF
            public final void LIZ() {
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.data.defaultdata.IDefaultHomeDataFactory
    public final C1BOV getDataSource() {
        if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
            return new C1BOV() { // from class: X.1BNS
                @Override // X.C1BOV
                public final void LIZIZ() {
                }

                @Override // X.C1BOV
                public final void LJI() {
                }

                @Override // X.C1BOV
                public final List<C1BNJ> LJ() {
                    return C1BNT.LIZ.LJ();
                }

                @Override // X.C1BOV
                public final List<C2208231BNy> LJFF() {
                    ArrayList arrayList = new ArrayList();
                    C2208231BNy c2208231BNy = new C2208231BNy(false, null, true, null);
                    c2208231BNy.LJIIJJI("hot_spot");
                    c2208231BNy.LJIIIZ("homepage_pad_hot");
                    List<MultiTabChangeEvent> list = C2208361BOl.LIZ;
                    c2208231BNy.LJIIJ(C2208361BOl.LIZLLL("homepage_pad_hot"));
                    c2208231BNy.LJI(C2208361BOl.LIZJ("homepage_pad_hot"));
                    arrayList.add(c2208231BNy);
                    C2208231BNy c2208231BNy2 = new C2208231BNy(false, null, true, null);
                    c2208231BNy2.LJIIJJI("live");
                    c2208231BNy2.LJIIIZ("homepage_tablive");
                    c2208231BNy2.LJIIJ(C2208361BOl.LIZLLL("homepage_tablive"));
                    c2208231BNy2.LJI(C2208361BOl.LIZJ("homepage_tablive"));
                    arrayList.add(c2208231BNy2);
                    if (!PadSupportFilterTabExperiment.LIZ()) {
                        C2208231BNy c2208231BNy3 = new C2208231BNy(false, null, true, null);
                        c2208231BNy3.LJIIJJI("game");
                        c2208231BNy3.LJIIIZ("homepage_pad_game");
                        c2208231BNy3.LJIIJ("游戏");
                        c2208231BNy3.LJI(C2208361BOl.LIZJ("homepage_pad_game"));
                        C1BNU c1bnu = new C1BNU(null, null, null);
                        JsonObject jsonObject = new JsonObject();
                        jsonObject.addProperty("refer_string", "pad_game");
                        jsonObject.addProperty("url_path", "feedtab://full_feed?source_path=%2Faweme%2Fv1%2Fpad%2Fgame%2Ffeed%2F&skylight_type=1&native_skylight_type=pad_game_skylight");
                        c1bnu.LIZLLL(jsonObject);
                        c2208231BNy3.LJIILLIIL(c1bnu);
                        arrayList.add(c2208231BNy3);
                    }
                    C2208231BNy c2208231BNy4 = new C2208231BNy(false, null, true, null);
                    c2208231BNy4.LJIIJJI("pad_polymeric_channel");
                    c2208231BNy4.LJIIIZ("homepage_pad_cinema");
                    c2208231BNy4.LJIIJ(C2208361BOl.LIZLLL("homepage_pad_cinema"));
                    c2208231BNy4.LJI(C2208361BOl.LIZJ("homepage_pad_cinema"));
                    C1BNU c1bnu2 = new C1BNU(null, null, null);
                    JsonObject jsonObject2 = new JsonObject();
                    jsonObject2.addProperty("page_key", "theater_main_v2");
                    jsonObject2.addProperty("refer_string", "pad_cinema");
                    c1bnu2.LIZLLL(jsonObject2);
                    c2208231BNy4.LJIILLIIL(c1bnu2);
                    arrayList.add(c2208231BNy4);
                    C2208231BNy c2208231BNy5 = new C2208231BNy(false, null, true, null);
                    c2208231BNy5.LJIIJJI("hangout");
                    c2208231BNy5.LJIIIZ("homepage_hangout");
                    c2208231BNy5.LJIIJ(C2208361BOl.LIZLLL("homepage_hangout"));
                    c2208231BNy5.LJI(C2208361BOl.LIZJ("homepage_hangout"));
                    C1BNU c1bnu3 = new C1BNU(null, null, null);
                    JsonObject jsonObject3 = new JsonObject();
                    jsonObject3.addProperty("need_show_bubble", Boolean.FALSE);
                    c1bnu3.LIZLLL(jsonObject3);
                    c2208231BNy5.LJIILLIIL(c1bnu3);
                    arrayList.add(c2208231BNy5);
                    if (!PadSupportFilterTabExperiment.LIZ()) {
                        C2208231BNy c2208231BNy6 = new C2208231BNy(false, null, true, null);
                        c2208231BNy6.LJIIJJI("feed");
                        c2208231BNy6.LJIIIZ("homepage_pad_kids_v2");
                        c2208231BNy6.LJIIJ("少儿");
                        c2208231BNy6.LJI("homepage_pad_kids");
                        C1BNU c1bnu4 = new C1BNU(null, null, null);
                        JsonObject jsonObject4 = new JsonObject();
                        jsonObject4.addProperty("refer_string", "homepage_pad_kids");
                        jsonObject4.addProperty("url_path", "feedtab://full_feed?source_path=%2Faweme%2Fv2%2Fpad%2Fchild%2Ffeed%2F&skylight_type=1&native_skylight_type=pad_children_skylight");
                        c1bnu4.LIZLLL(jsonObject4);
                        c2208231BNy6.LJIILLIIL(c1bnu4);
                        arrayList.add(c2208231BNy6);
                    }
                    C2208231BNy c2208231BNy7 = new C2208231BNy(false, null, true, null);
                    c2208231BNy7.LJIIJJI("nearby");
                    c2208231BNy7.LJIIIZ("homepage_nearby");
                    c2208231BNy7.LJIIJ(C2208361BOl.LIZLLL("homepage_nearby"));
                    c2208231BNy7.LJI(C2208361BOl.LIZJ("homepage_nearby"));
                    arrayList.add(c2208231BNy7);
                    C2208231BNy c2208231BNy8 = new C2208231BNy(false, null, true, null);
                    c2208231BNy8.LJIIJJI("homepage_playlet_stream");
                    c2208231BNy8.LJIIIZ("homepage_playlet_stream");
                    c2208231BNy8.LJIIJ("短剧");
                    c2208231BNy8.LJI("homepage_playlet_stream");
                    arrayList.add(c2208231BNy8);
                    C2208231BNy c2208231BNy9 = new C2208231BNy(false, null, true, null);
                    c2208231BNy9.LJIIJJI("follow");
                    c2208231BNy9.LJIIIZ("homepage_follow");
                    c2208231BNy9.LJIIJ(C2208361BOl.LIZLLL("homepage_follow"));
                    c2208231BNy9.LJI(C2208361BOl.LIZJ("homepage_follow"));
                    arrayList.add(c2208231BNy9);
                    C2208231BNy c2208231BNy10 = new C2208231BNy(false, null, true, null);
                    c2208231BNy10.LJIIJJI("pad_polymeric_channel");
                    c2208231BNy10.LJIIIZ("homepage_mediumvideo");
                    IMLVideoChannelService.LIZ.getClass();
                    c2208231BNy10.LJIIJ(C1268960j19.LIZ().LIZIZ());
                    c2208231BNy10.LJI("homepage_mediumvideo");
                    arrayList.add(c2208231BNy10);
                    if (HomePageTabDefaultDataChangeExp.LIZ()) {
                        C2208231BNy c2208231BNy11 = new C2208231BNy(false, null, true, null);
                        c2208231BNy11.LJIIJJI("xtab_container");
                        c2208231BNy11.LJIIIZ("homepage_hot_container");
                        c2208231BNy11.LJIIJ("推荐");
                        c2208231BNy11.LJI("homepage_hot");
                        ArrayList arrayList2 = new ArrayList();
                        C2208231BNy c2208231BNy12 = new C2208231BNy(false, null, true, null);
                        c2208231BNy12.LJIIJJI("recommend");
                        c2208231BNy12.LJIIIZ("homepage_hot");
                        c2208231BNy12.LJIIJ(C2208361BOl.LIZLLL("homepage_hot"));
                        c2208231BNy12.LJI(C2208361BOl.LIZJ("homepage_hot"));
                        arrayList2.add(c2208231BNy12);
                        c2208231BNy11.LJIILLIIL(new C1BNU(new C1BNV(arrayList2), null, null));
                        arrayList.add(c2208231BNy11);
                        return arrayList;
                    }
                    C2208231BNy c2208231BNy13 = new C2208231BNy(false, null, true, null);
                    c2208231BNy13.LJIIJJI("recommend");
                    c2208231BNy13.LJIIIZ("homepage_hot");
                    c2208231BNy13.LJIIJ(C2208361BOl.LIZLLL("homepage_hot"));
                    c2208231BNy13.LJI(C2208361BOl.LIZJ("homepage_hot"));
                    arrayList.add(c2208231BNy13);
                    return arrayList;
                }

                @Override // X.C1BOV
                public final String LIZ(String containerTab) {
                    Intrinsics.checkNotNullParameter(containerTab, "containerTab");
                    return LIZJ(containerTab);
                }

                @Override // X.C1BOV
                public final String LIZJ(String containerTab) {
                    Intrinsics.checkNotNullParameter(containerTab, "containerTab");
                    String str = "homepage_home";
                    if (!Intrinsics.areEqual(containerTab, "root")) {
                        str = null;
                        if (Intrinsics.areEqual(containerTab, "homepage_home")) {
                            Iterator it = ((ArrayList) LJFF()).iterator();
                            while (it.hasNext()) {
                                Object next = it.next();
                                if (Intrinsics.areEqual(((C1BNK) next).LIZLLL(), "homepage_hot_container")) {
                                    if (next != null) {
                                        return "homepage_hot_container";
                                    }
                                    return "homepage_hot";
                                }
                            }
                            return "homepage_hot";
                        }
                    }
                    return str;
                }
            };
        }
        return C1BNT.LIZ;
    }
}
