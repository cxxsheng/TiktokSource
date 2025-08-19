package com.ss.android.ugc.aweme.im.sdk.chat.strategy;

import X.C445510HSg;
import X.InterfaceC1735810vA8;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.emoji.bean.DanmuEmoji;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.SpecialResources;
import com.ss.android.ugc.aweme.emoji.model.InteractiveEmojiResource;
import com.ss.android.ugc.aweme.im.sdk.abtest.AbMemoryCacheOpt;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.pluspanel.PlusPanelStruct;
import com.ss.android.ugc.aweme.im.sdk.resource.ActionbarButtonConf;
import com.ss.android.ugc.aweme.im.sdk.resource.ActionbarConf;
import com.ss.android.ugc.aweme.im.sdk.resource.ActionbarShowInfo;
import com.ss.android.ugc.aweme.im.service.model.CloneXVirtualImages;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class StrategyConfigData extends BaseResponse {
    public static final Parcelable.Creator<StrategyConfigData> CREATOR = new C445510HSg(StrategyConfigData.class);

    @SerializedName("ai_emoji_conf")
    public Map<String, AIEmojiConf> A;

    @SerializedName("flame_achieve_dashboard")
    public Map<String, FlameAchieveConfig> B;

    @SerializedName("im_hunter_page_config")
    public Map<String, FlameAchieveConfig> C;

    @SerializedName("pet_elf_task")
    public Map<String, PetElfTaskListConfig> D;

    @SerializedName("voice_emoji")
    public Map<String, VoiceEmojiConfig> E;

    @SerializedName("im_menu")
    public Map<String, ServiceComponentConf> F;

    @SerializedName("im_menu_diff")
    public Map<String, ServiceComponentConf> G;

    @SerializedName("index_menu_local")
    public Map<Integer, MenuItemOtherStruct> H;

    @SerializedName("plus_panel")
    public Map<String, ServiceComponentConf> I;

    /* renamed from: J, reason: collision with root package name */
    @SerializedName("plus_panel_diff")
    public Map<String, ServiceComponentConf> f10658J;

    @SerializedName("index_panel_local")
    public Map<Integer, PlusPanelStruct> K;

    @SerializedName("diverter_tags")
    public Map<String, String> L;

    @SerializedName("report_toggles")
    public Map<String, Integer> M;

    @SerializedName("danmaku_emoji")
    public Map<String, DanmuEmoji> N;

    /* renamed from: O, reason: collision with root package name */
    @SerializedName("conversation_banner")
    public Map<String, ConversationTopBannerConf> f10659O;

    @SerializedName("emoji_zip")
    public Map<String, ImAnimateEmojiResource> P;

    @SerializedName("share_list_config")
    public Map<String, ? extends ShareListConfig> Q;

    @SerializedName("chat_room_route")
    public Map<String, ChatRoomRouteConfig> R;

    @SerializedName("share_panel_func_config")
    public Map<String, SharePanelFuncConfig> S;

    @SerializedName("decision_trees")
    public final Map<String, StrategyTreeInfo> a;

    @SerializedName("index_nodes_local")
    public Map<Integer, StrategyIndexNode> b;

    @SerializedName("light_interaction_skylight")
    public Map<String, LightInteractionForSkylights> c;

    @SerializedName("actionbar")
    public Map<String, ActionbarConf> d;

    @SerializedName("enterprise_actionbar")
    public Map<String, ActionbarConf> e;

    @SerializedName("actionbar_diff")
    public Map<String, ActionbarConf> f;

    @SerializedName("service_im_action_bar")
    public Map<String, ActionbarConf> g;

    @SerializedName("service_im_action_bar_diff")
    public Map<String, ActionbarConf> h;

    @SerializedName("feature_panel_single_base")
    public Map<String, FeaturePanelListConfig> i;

    @SerializedName("feature_panel_single_diff")
    public Map<String, FeaturePanelListDiffConfig> j;

    @SerializedName("feature_panel_active_animation")
    public Map<String, FeaturePanelBreathAnimationConf> k;

    @SerializedName("index_show_local")
    public Map<Integer, ActionbarShowInfo> l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("fans_group_operation")
    public Map<String, FansGroupOperationBannerConf> f10660m;

    @SerializedName("icon_config")
    public Map<String, IconConfig> n;

    @SerializedName("feed_popup_config")
    public Map<String, PopupConf> o;

    @SerializedName("virtual_image_interaction")
    public Map<String, CloneXVirtualImages> p;

    @SerializedName("light_interaction_entry")
    public Map<String, EntryLightInteractionListConf> q;

    @SerializedName("err_scenes")
    public final List<String> r;

    @SerializedName("do_not_retry")
    public final boolean s;

    /* renamed from: t, reason: collision with root package name */
    @SerializedName("interactive_resource_config")
    public Map<String, InteractiveResourceConfig> f10661t;

    @SerializedName("index_interactive")
    public Map<Integer, InteractiveEmojiResource> u;

    @SerializedName("index_special_local")
    public Map<Integer, SpecialResources> v;

    @SerializedName("skylight_sort")
    public Map<String, SkyLightGroupSort> w;

    @SerializedName("skylight_group_sort")
    public Map<String, SkyLightGroupSort> x;

    @SerializedName("answer_trans")
    public Map<String, AnswerTransList> y;

    @SerializedName("common_resources")
    public Map<String, CommonResourceConfig> z;

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse, com.ss.android.ugc.aweme.base.api.ModelChecker, android.os.Parcelable
    public final int describeContents() {
        return super.describeContents();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse, com.ss.android.ugc.aweme.base.api.ModelChecker, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeMap(this.a);
        parcel.writeMap(this.b);
        parcel.writeMap(this.c);
        parcel.writeMap(this.d);
        parcel.writeMap(this.e);
        parcel.writeMap(this.f);
        parcel.writeMap(this.g);
        parcel.writeMap(this.h);
        parcel.writeMap(this.i);
        parcel.writeMap(this.j);
        parcel.writeMap(this.k);
        parcel.writeMap(this.l);
        parcel.writeMap(this.f10660m);
        parcel.writeMap(this.n);
        parcel.writeMap(this.o);
        parcel.writeMap(this.p);
        parcel.writeMap(this.q);
        parcel.writeStringList(this.r);
        parcel.writeByte(this.s ? (byte) 1 : (byte) 0);
        parcel.writeMap(this.f10661t);
        parcel.writeMap(this.u);
        parcel.writeMap(this.v);
        parcel.writeMap(this.w);
        parcel.writeMap(this.x);
        parcel.writeMap(this.y);
        parcel.writeMap(this.z);
        parcel.writeMap(this.A);
        parcel.writeMap(this.B);
        parcel.writeMap(this.C);
        parcel.writeMap(this.D);
        parcel.writeMap(this.E);
        parcel.writeMap(this.F);
        parcel.writeMap(this.G);
        parcel.writeMap(this.H);
        parcel.writeMap(this.I);
        parcel.writeMap(this.f10658J);
        parcel.writeMap(this.K);
        parcel.writeMap(this.L);
        parcel.writeMap(this.M);
        parcel.writeMap(this.N);
        parcel.writeMap(this.f10659O);
        parcel.writeMap(this.P);
        parcel.writeMap(this.Q);
        parcel.writeMap(this.R);
        parcel.writeMap(this.S);
    }

    public final Map<String, ActionbarConf> LJJLIIIJLJLI() {
        return this.d;
    }

    public final Map<String, ActionbarConf> LJJLIIIJLLLLLLLZ() {
        return this.f;
    }

    public final Map<String, AIEmojiConf> LJJLIIJ() {
        return this.A;
    }

    public final Map<String, ImAnimateEmojiResource> LJJLJ() {
        return this.P;
    }

    public final Map<String, ChatRoomRouteConfig> LJJLJLI() {
        return this.R;
    }

    public final Map<String, CommonResourceConfig> LJJLL() {
        return this.z;
    }

    public final Map<String, ConversationTopBannerConf> LJJZ() {
        return this.f10659O;
    }

    public final Map<String, DanmuEmoji> LJJZZI() {
        return this.N;
    }

    public final Map<String, String> LJJZZIII() {
        return this.L;
    }

    public final boolean LJLI() {
        return this.s;
    }

    public final Map<String, ActionbarConf> LJLIIL() {
        return this.e;
    }

    public final List<String> LJLIL() {
        return this.r;
    }

    public final Map<String, AnswerTransList> LJLILLLLZI() {
        return this.y;
    }

    public final Map<String, FansGroupOperationBannerConf> LJLJJI() {
        return this.f10660m;
    }

    public final Map<String, FeaturePanelListConfig> LJLJJL() {
        return this.i;
    }

    public final Map<String, FeaturePanelListDiffConfig> LJLJJLL() {
        return this.j;
    }

    public final Map<String, FeaturePanelBreathAnimationConf> LJLJL() {
        return this.k;
    }

    public final Map<String, PopupConf> LJLJLJ() {
        return this.o;
    }

    public final Map<String, FlameAchieveConfig> LJLJLLL() {
        return this.B;
    }

    public final Map<String, IconConfig> LJLL() {
        return this.n;
    }

    public final Map<String, FlameAchieveConfig> LJLLI() {
        return this.C;
    }

    public final Map<Integer, ActionbarShowInfo> LJLLILLLL() {
        return this.l;
    }

    public final Map<Integer, InteractiveEmojiResource> LJLLJ() {
        return this.u;
    }

    public final Map<Integer, MenuItemOtherStruct> LJLLL() {
        return this.H;
    }

    public final Map<Integer, StrategyIndexNode> LJLLLL() {
        return this.b;
    }

    public final Map<Integer, PlusPanelStruct> LJLLLLLL() {
        return this.K;
    }

    public final Map<Integer, SpecialResources> LJLZ() {
        return this.v;
    }

    public final Map<String, InteractiveResourceConfig> LJZI() {
        return this.f10661t;
    }

    public final Map<String, EntryLightInteractionListConf> LL() {
        return this.q;
    }

    public final Map<String, LightInteractionForSkylights> LLD() {
        return this.c;
    }

    public final Map<String, ServiceComponentConf> LLF() {
        return this.F;
    }

    public final Map<String, ServiceComponentConf> LLFF() {
        return this.G;
    }

    public final Map<String, ServiceComponentConf> LLFFF() {
        return this.I;
    }

    public final Map<String, ServiceComponentConf> LLI() {
        return this.f10658J;
    }

    public final Map<String, PetElfTaskListConfig> LLIFFJFJJ() {
        return this.D;
    }

    public final Map<String, Integer> LLII() {
        return this.M;
    }

    public final Map<String, ActionbarConf> LLIIII() {
        return this.g;
    }

    public final Map<String, ActionbarConf> LLIIIILZ() {
        return this.h;
    }

    public final Map<String, ShareListConfig> LLIIIJ() {
        return this.Q;
    }

    public final Map<String, SharePanelFuncConfig> LLIIIL() {
        return this.S;
    }

    public final Map<String, SkyLightGroupSort> LLIIJI() {
        return this.x;
    }

    public final Map<String, SkyLightGroupSort> LLIIL() {
        return this.w;
    }

    public final Map<String, StrategyTreeInfo> LLIILII() {
        return this.a;
    }

    public final Map<String, CloneXVirtualImages> LLIILZL() {
        return this.p;
    }

    public final Map<String, VoiceEmojiConfig> LLIIZ() {
        return this.E;
    }

    public StrategyConfigData() {
        this.b = new LinkedHashMap();
        this.l = new LinkedHashMap();
        this.s = true;
        this.u = new LinkedHashMap();
        this.v = new LinkedHashMap();
        this.H = new LinkedHashMap();
        this.K = new LinkedHashMap();
    }

    public final void LLJLLIL() {
        if (Intrinsics.areEqual(AbMemoryCacheOpt.LIZ().LJ(), Boolean.TRUE)) {
            try {
                LLLFFI();
                LLJZ();
                LLL();
                LLLF();
                LLLFF();
                IMLog2.LIZJ(IMModuleTag.STRATEGY, "transform success");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.str.str37", "tra2", "java/lang/Exception", ProfileManager.VERSION);
                IMLog2.LIZLLL(IMModuleTag.STRATEGY, "transform fail", e);
            }
        }
    }

    public final void LLJZ() {
        Integer numValueOf;
        ArrayList arrayList = new ArrayList();
        int iLLJLLL = LLJLLL(arrayList, this.d);
        int iLLJLLL2 = LLJLLL(arrayList, this.e);
        int iLLJLLL3 = LLJLLL(arrayList, this.f);
        int iLLJLLL4 = LLJLLL(arrayList, this.g);
        int iLLJLLL5 = LLJLLL(arrayList, this.h);
        arrayList.clear();
        IMModuleTag iMModuleTag = IMModuleTag.STRATEGY;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("transformActionBar size =");
        sb.append(iLLJLLL + iLLJLLL2 + iLLJLLL3 + iLLJLLL4 + iLLJLLL5);
        sb.append(" indexSize = ");
        Map<Integer, ActionbarShowInfo> map = this.l;
        if (map != null) {
            numValueOf = Integer.valueOf(map.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
    }

    public final void LLLFF() {
        Integer numValueOf;
        Collection<ServiceComponentConf> collectionValues;
        ArrayList arrayList = new ArrayList();
        Map<String, ServiceComponentConf> map = this.I;
        int i = 0;
        if (map != null && (collectionValues = map.values()) != null) {
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                List<ServiceComponentSingleConf> listLIZLLL = ((ServiceComponentConf) it.next()).LIZLLL();
                if (listLIZLLL != null) {
                    for (ServiceComponentSingleConf serviceComponentSingleConf : listLIZLLL) {
                        if (serviceComponentSingleConf.LJII() != null) {
                            i++;
                            LLJZIJLIL(serviceComponentSingleConf.LJII(), arrayList, this.K);
                        }
                    }
                }
            }
        }
        IMModuleTag iMModuleTag = IMModuleTag.STRATEGY;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("transformPanelData size ");
        sb.append(i);
        sb.append(" = indexSize = ");
        Map<Integer, PlusPanelStruct> map2 = this.K;
        if (map2 != null) {
            numValueOf = Integer.valueOf(map2.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
    }

    public final void LLLFFI() {
        Integer numValueOf;
        Collection<StrategyTreeInfo> collectionValues;
        ArrayList<String> arrayList = new ArrayList<>();
        Map<String, StrategyTreeInfo> map = this.a;
        int iLLILII = 0;
        if (map != null && (collectionValues = map.values()) != null) {
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                iLLILII += LLILII(((StrategyTreeInfo) it.next()).LIZIZ(), arrayList);
            }
        }
        IMModuleTag iMModuleTag = IMModuleTag.STRATEGY;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("transform strategyTrees indexNodeSize = ");
        Map<Integer, StrategyIndexNode> map2 = this.b;
        if (map2 != null) {
            numValueOf = Integer.valueOf(map2.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" NodeSize = ");
        sb.append(iLLILII);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
    }

    public final void LLL() {
        int i;
        Integer numValueOf;
        Integer numValueOf2;
        Collection<InteractiveResourceConfig> collectionValues;
        int size;
        int size2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Map<String, InteractiveResourceConfig> map = this.f10661t;
        int i2 = 0;
        if (map != null && (collectionValues = map.values()) != null) {
            i2 = 0;
            i = 0;
            for (InteractiveResourceConfig interactiveResourceConfig : collectionValues) {
                List<InteractiveEmojiResource> listLIZJ = interactiveResourceConfig.LIZJ();
                if (listLIZJ != null) {
                    size = listLIZJ.size();
                } else {
                    size = 0;
                }
                i2 += size;
                List<InteractiveEmojiResource> listLIZJ2 = interactiveResourceConfig.LIZJ();
                if (listLIZJ2 != null) {
                    Iterator<T> it = listLIZJ2.iterator();
                    while (it.hasNext()) {
                        LLJZIJLIL((InteractiveEmojiResource) it.next(), arrayList, this.u);
                    }
                }
                List<SpecialResources> listLIZLLL = interactiveResourceConfig.LIZLLL();
                if (listLIZLLL != null) {
                    size2 = listLIZLLL.size();
                } else {
                    size2 = 0;
                }
                i += size2;
                List<SpecialResources> listLIZLLL2 = interactiveResourceConfig.LIZLLL();
                if (listLIZLLL2 != null) {
                    Iterator<T> it2 = listLIZLLL2.iterator();
                    while (it2.hasNext()) {
                        LLJZIJLIL((SpecialResources) it2.next(), arrayList2, this.v);
                    }
                }
            }
        } else {
            i = 0;
        }
        IMModuleTag iMModuleTag = IMModuleTag.STRATEGY;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("interactiveResource interactiveSizeNode = ");
        sb.append(i2);
        sb.append(" indexSize = ");
        Map<Integer, InteractiveEmojiResource> map2 = this.u;
        if (map2 != null) {
            numValueOf = Integer.valueOf(map2.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("specialResource specialSizeNode = ");
        sb2.append(i);
        sb2.append(" indexSize = ");
        Map<Integer, SpecialResources> map3 = this.v;
        if (map3 != null) {
            numValueOf2 = Integer.valueOf(map3.size());
        } else {
            numValueOf2 = null;
        }
        sb2.append(numValueOf2);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
    }

    public final void LLLF() {
        int iLLIL;
        Integer numValueOf;
        Collection<ServiceComponentConf> collectionValues;
        Collection<ServiceComponentConf> collectionValues2;
        ArrayList<String> arrayList = new ArrayList<>();
        Map<String, ServiceComponentConf> map = this.F;
        int iLLIL2 = 0;
        if (map != null && (collectionValues2 = map.values()) != null) {
            Iterator<T> it = collectionValues2.iterator();
            iLLIL = 0;
            while (it.hasNext()) {
                List<ServiceComponentSingleConf> listLIZLLL = ((ServiceComponentConf) it.next()).LIZLLL();
                if (listLIZLLL != null) {
                    Iterator<T> it2 = listLIZLLL.iterator();
                    while (it2.hasNext()) {
                        iLLIL += LLIL(((ServiceComponentSingleConf) it2.next()).LJFF(), arrayList);
                    }
                }
            }
        } else {
            iLLIL = 0;
        }
        Map<String, ServiceComponentConf> map2 = this.G;
        if (map2 != null && (collectionValues = map2.values()) != null) {
            Iterator<T> it3 = collectionValues.iterator();
            while (it3.hasNext()) {
                List<ServiceComponentSingleConf> listLIZLLL2 = ((ServiceComponentConf) it3.next()).LIZLLL();
                if (listLIZLLL2 != null) {
                    Iterator<T> it4 = listLIZLLL2.iterator();
                    while (it4.hasNext()) {
                        iLLIL2 += LLIL(((ServiceComponentSingleConf) it4.next()).LJFF(), arrayList);
                    }
                }
            }
        }
        IMModuleTag iMModuleTag = IMModuleTag.STRATEGY;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("transformMenuData size = ");
        sb.append(iLLIL + iLLIL2);
        sb.append(" menuSize = ");
        sb.append(iLLIL);
        sb.append(" menuDiffSize = ");
        sb.append(iLLIL2);
        sb.append(" indexSize = ");
        Map<Integer, MenuItemOtherStruct> map3 = this.H;
        if (map3 != null) {
            numValueOf = Integer.valueOf(map3.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
    }

    public final void LLILIL(Map<String, ActionbarConf> map) {
        this.d = map;
    }

    public final void LLILL(Map<String, ActionbarConf> map) {
        this.f = map;
    }

    public final void LLILLIZIL(Map<String, AIEmojiConf> map) {
        this.A = map;
    }

    public final void LLILLJJLI(Map<String, ImAnimateEmojiResource> map) {
        this.P = map;
    }

    public final void LLILLL(Map<String, ChatRoomRouteConfig> map) {
        this.R = map;
    }

    public final void LLILZ(Map<String, CommonResourceConfig> map) {
        this.z = map;
    }

    public final void LLILZIL(Map<String, ConversationTopBannerConf> map) {
        this.f10659O = map;
    }

    public final void LLILZLL(Map<String, DanmuEmoji> map) {
        this.N = map;
    }

    public final void LLIZ(Map<String, AnswerTransList> map) {
        this.y = map;
    }

    public final void LLIZLLLIL(Map<String, FansGroupOperationBannerConf> map) {
        this.f10660m = map;
    }

    public final void LLJ(Map<String, FeaturePanelListConfig> map) {
        this.i = map;
    }

    public final void LLJI(Map<String, FeaturePanelListDiffConfig> map) {
        this.j = map;
    }

    public final void LLJIJIL(Map<String, FeaturePanelBreathAnimationConf> map) {
        this.k = map;
    }

    public final void LLJILJIL(Map<String, PopupConf> map) {
        this.o = map;
    }

    public final void LLJILJILJ(Map<String, FlameAchieveConfig> map) {
        this.B = map;
    }

    public final void LLJILLL(Map<String, IconConfig> map) {
        this.n = map;
    }

    public final void LLJJ(Map<String, FlameAchieveConfig> map) {
        this.C = map;
    }

    public final void LLJJI(Map<String, InteractiveResourceConfig> map) {
        this.f10661t = map;
    }

    public final void LLJJIII(Map<String, EntryLightInteractionListConf> map) {
        this.q = map;
    }

    public final void LLJJIJI(Map<String, LightInteractionForSkylights> map) {
        this.c = map;
    }

    public final void LLJJIJIIJIL(Map<String, ServiceComponentConf> map) {
        this.F = map;
    }

    public final void LLJJIJIL(Map<String, ServiceComponentConf> map) {
        this.G = map;
    }

    public final void LLJJJIL(Map<String, ServiceComponentConf> map) {
        this.I = map;
    }

    public final void LLJJJJ(Map<String, PetElfTaskListConfig> map) {
        this.D = map;
    }

    public final void LLJJJJJIL(Map<String, ActionbarConf> map) {
        this.g = map;
    }

    public final void LLJJJJLIIL(Map<String, ActionbarConf> map) {
        this.h = map;
    }

    public final void LLJJL(Map<String, ? extends ShareListConfig> map) {
        this.Q = map;
    }

    public final void LLJJLIIIJLLLLLLLZ(Map<String, SharePanelFuncConfig> map) {
        this.S = map;
    }

    public final void LLJL(Map<String, SkyLightGroupSort> map) {
        this.x = map;
    }

    public final void LLJLIL(Map<String, SkyLightGroupSort> map) {
        this.w = map;
    }

    public final void LLJLILLLLZIIL(Map<String, CloneXVirtualImages> map) {
        this.p = map;
    }

    public final void LLJLL(Map<String, VoiceEmojiConfig> map) {
        this.E = map;
    }

    public StrategyConfigData(Parcel parcel) {
        super(parcel);
        this.b = new LinkedHashMap();
        this.l = new LinkedHashMap();
        this.s = true;
        this.u = new LinkedHashMap();
        this.v = new LinkedHashMap();
        this.H = new LinkedHashMap();
        this.K = new LinkedHashMap();
        this.a = parcel.readHashMap(StrategyConfigData.class.getClassLoader());
        this.b = parcel.readHashMap(StrategyConfigData.class.getClassLoader());
        this.c = parcel.readHashMap(StrategyConfigData.class.getClassLoader());
        this.d = parcel.readHashMap(StrategyConfigData.class.getClassLoader());
        this.e = parcel.readHashMap(StrategyConfigData.class.getClassLoader());
        this.f = parcel.readHashMap(StrategyConfigData.class.getClassLoader());
        this.g = parcel.readHashMap(StrategyConfigData.class.getClassLoader());
        this.h = parcel.readHashMap(StrategyConfigData.class.getClassLoader());
        this.i = parcel.readHashMap(StrategyConfigData.class.getClassLoader());
        this.j = parcel.readHashMap(StrategyConfigData.class.getClassLoader());
        this.k = parcel.readHashMap(StrategyConfigData.class.getClassLoader());
        this.l = parcel.readHashMap(StrategyConfigData.class.getClassLoader());
        this.f10660m = parcel.readHashMap(StrategyConfigData.class.getClassLoader());
        this.n = parcel.readHashMap(StrategyConfigData.class.getClassLoader());
        this.o = parcel.readHashMap(StrategyConfigData.class.getClassLoader());
        this.p = parcel.readHashMap(StrategyConfigData.class.getClassLoader());
        this.q = parcel.readHashMap(StrategyConfigData.class.getClassLoader());
        this.r = parcel.createStringArrayList();
        this.s = parcel.readByte() != 0;
        this.f10661t = parcel.readHashMap(StrategyConfigData.class.getClassLoader());
        this.u = parcel.readHashMap(StrategyConfigData.class.getClassLoader());
        this.v = parcel.readHashMap(StrategyConfigData.class.getClassLoader());
        this.w = parcel.readHashMap(StrategyConfigData.class.getClassLoader());
        this.x = parcel.readHashMap(StrategyConfigData.class.getClassLoader());
        this.y = parcel.readHashMap(StrategyConfigData.class.getClassLoader());
        this.z = parcel.readHashMap(StrategyConfigData.class.getClassLoader());
        this.A = parcel.readHashMap(StrategyConfigData.class.getClassLoader());
        this.B = parcel.readHashMap(StrategyConfigData.class.getClassLoader());
        this.C = parcel.readHashMap(StrategyConfigData.class.getClassLoader());
        this.D = parcel.readHashMap(StrategyConfigData.class.getClassLoader());
        this.E = parcel.readHashMap(StrategyConfigData.class.getClassLoader());
        this.F = parcel.readHashMap(StrategyConfigData.class.getClassLoader());
        this.G = parcel.readHashMap(StrategyConfigData.class.getClassLoader());
        this.H = parcel.readHashMap(StrategyConfigData.class.getClassLoader());
        this.I = parcel.readHashMap(StrategyConfigData.class.getClassLoader());
        this.f10658J = parcel.readHashMap(StrategyConfigData.class.getClassLoader());
        this.K = parcel.readHashMap(StrategyConfigData.class.getClassLoader());
        this.L = parcel.readHashMap(StrategyConfigData.class.getClassLoader());
        this.M = parcel.readHashMap(StrategyConfigData.class.getClassLoader());
        this.N = parcel.readHashMap(StrategyConfigData.class.getClassLoader());
        this.f10659O = parcel.readHashMap(StrategyConfigData.class.getClassLoader());
        this.P = parcel.readHashMap(StrategyConfigData.class.getClassLoader());
        this.Q = parcel.readHashMap(StrategyConfigData.class.getClassLoader());
        this.R = parcel.readHashMap(StrategyConfigData.class.getClassLoader());
        this.S = parcel.readHashMap(StrategyConfigData.class.getClassLoader());
    }

    public final int LLIL(MenuItemOtherStruct menuItemOtherStruct, ArrayList<String> arrayList) {
        if (menuItemOtherStruct != null && menuItemOtherStruct.getIndex() == null) {
            LLJZIJLIL(menuItemOtherStruct, arrayList, this.H);
            List<MenuItemOtherStruct> subMenuItems = menuItemOtherStruct.getSubMenuItems();
            int iLLIL = 1;
            if (subMenuItems != null) {
                Iterator<T> it = subMenuItems.iterator();
                while (it.hasNext()) {
                    iLLIL += LLIL((MenuItemOtherStruct) it.next(), arrayList);
                }
            }
            return iLLIL;
        }
        return 0;
    }

    public final int LLILII(StrategyNode strategyNode, ArrayList<String> arrayList) {
        List<StrategyNode> listLIZLLL;
        if (strategyNode != null && strategyNode.LIZJ() == null) {
            LLJZIJLIL(strategyNode, arrayList, this.b);
            int iLLILII = 1;
            if (strategyNode.LIZLLL() != null && (listLIZLLL = strategyNode.LIZLLL()) != null) {
                Iterator<T> it = listLIZLLL.iterator();
                while (it.hasNext()) {
                    iLLILII += LLILII((StrategyNode) it.next(), arrayList);
                }
            }
            return iLLILII;
        }
        return 0;
    }

    public final int LLJLLL(ArrayList arrayList, Map map) {
        Collection collectionValues;
        int size;
        int i = 0;
        if (map != null && (collectionValues = map.values()) != null) {
            Iterator it = collectionValues.iterator();
            i = 0;
            while (it.hasNext()) {
                List<ActionbarButtonConf> listLIZJ = ((ActionbarConf) it.next()).LIZJ();
                if (listLIZJ != null) {
                    for (ActionbarButtonConf actionbarButtonConf : listLIZJ) {
                        List<ActionbarShowInfo> listLJI = actionbarButtonConf.LJI();
                        if (listLJI != null) {
                            Iterator<T> it2 = listLJI.iterator();
                            while (it2.hasNext()) {
                                LLJZIJLIL((ActionbarShowInfo) it2.next(), arrayList, this.l);
                            }
                        }
                        LLJZIJLIL(actionbarButtonConf.LIZJ(), arrayList, this.l);
                        List<ActionbarShowInfo> listLJI2 = actionbarButtonConf.LJI();
                        if (listLJI2 != null) {
                            size = listLJI2.size();
                        } else {
                            size = 0;
                        }
                        i += size;
                        if (actionbarButtonConf.LIZJ() != null) {
                            i++;
                        }
                    }
                }
            }
        }
        return i;
    }

    public static void LLJZIJLIL(InterfaceC1735810vA8 interfaceC1735810vA8, ArrayList arrayList, Map map) {
        Pair pair;
        if (interfaceC1735810vA8 != null) {
            String strBuildIndex = interfaceC1735810vA8.buildIndex();
            if (arrayList.contains(strBuildIndex)) {
                pair = new Pair(Integer.valueOf(arrayList.indexOf(strBuildIndex) + 1), null);
            } else {
                arrayList.add(strBuildIndex);
                int size = arrayList.size();
                pair = new Pair(Integer.valueOf(size), interfaceC1735810vA8.buildIndexNode(size));
            }
            interfaceC1735810vA8.clearWithIndex(((Number) pair.getFirst()).intValue());
            int iIntValue = ((Number) pair.getFirst()).intValue();
            Object second = pair.getSecond();
            if (second != null && map != null) {
                map.put(Integer.valueOf(iIntValue), second);
            }
        }
    }
}
