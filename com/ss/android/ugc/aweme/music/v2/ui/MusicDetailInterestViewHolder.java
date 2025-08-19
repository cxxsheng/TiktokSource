package com.ss.android.ugc.aweme.music.v2.ui;

import X.C05N4;
import X.C05Q9;
import X.C424370Gdk;
import X.C601502Gc;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.widget.LinearLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.material.model.MaterialStruct;
import com.ss.android.ugc.aweme.music.model.ClipMaterialInfo;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.MusicDetail;
import com.ss.android.ugc.aweme.music.model.MusicInterestData;
import com.ss.android.ugc.aweme.music.model.MusicMultiDetail;
import com.ss.android.ugc.aweme.music.model.template.InsertCommonEntranceResponse;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import com.ss.android.ugc.aweme.music.v2.ab.MusicDetailCommonEntranceCell;
import com.ss.android.ugc.aweme.music.v2.ab.MusicDetailCommonEntranceCellPriorityShow;
import com.ss.android.ugc.aweme.music.v2.ab.MusicDetailEntranceCellChangeScroll;
import com.ss.android.ugc.aweme.music.v2.ab.MusicOneClickFilmEntranceCell;
import com.ss.android.ugc.aweme.music.v2.viewmodel.MusicDetailViewModel;
import com.ss.android.ugc.aweme.music.v2.viewmodel.MusicInterestViewModel;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS44S0301000_28;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class MusicDetailInterestViewHolder extends RecyclerView.ViewHolder {
    public final Context a;
    public final LifecycleOwner b;
    public final LinearLayout c;
    public C05N4 d;
    public RecyclerView e;
    public MusicInterestData f;
    public final MusicDetailViewModel g;
    public final MusicInterestViewModel h;
    public final Lazy i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11415m;
    public String n;
    public String o;
    public Boolean p;
    public String q;
    public Integer r;
    public Integer s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f11416t;
    public int u;
    public volatile boolean v;
    public final Lazy w;

    public final Music o2() {
        MusicDetail value = this.g.f.getValue();
        if (value != null) {
            return value.LJJLIIIJLJLI();
        }
        return null;
    }

    public static boolean s2(NewFaceStickerBean newFaceStickerBean) {
        if (C424370Gdk.LIZLLL(newFaceStickerBean) && IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).imageTemplateService("music_detail").enableImageTemplateAnchorInAllPlace()) {
            return true;
        }
        return false;
    }

    public final String q2(MaterialStruct materialStruct, MusicDetailFragmentData musicDetailFragmentData) throws JSONException {
        Uri uri;
        JSONObject jSONObjectLJJIIJZLJL;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String string;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        String queryParameter;
        String useSameAction;
        MusicDetail value = this.g.f.getValue();
        Object objOpt = null;
        if (value != null && (useSameAction = value.getUseSameAction()) != null) {
            uri = Uri.parse(useSameAction);
        } else {
            uri = null;
        }
        if (uri != null && (queryParameter = uri.getQueryParameter("config")) != null) {
            jSONObjectLJJIIJZLJL = CommonUtilsKt.LJJIIJZLJL(queryParameter);
            if (jSONObjectLJJIIJZLJL != null) {
                objOpt = jSONObjectLJJIIJZLJL.opt("biz_data");
            }
        } else {
            jSONObjectLJJIIJZLJL = null;
        }
        if ((objOpt instanceof JSONObject) && (jSONObject = (JSONObject) objOpt) != null) {
            jSONObject.put("enter_method", "jianying_mv_try");
            Object objOpt2 = jSONObject.opt("core_track_params");
            if ((objOpt2 instanceof JSONObject) && (jSONObject2 = (JSONObject) objOpt2) != null) {
                jSONObject2.put("shoot_enter_method", "jianying_mv_try");
                jSONObject2.put("jianying_mv_id", materialStruct.LJFF());
                jSONObject2.put("ugid", musicDetailFragmentData.getUgId());
            }
        }
        if (uri != null) {
            if (jSONObjectLJJIIJZLJL == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJJIIJZLJL)) == null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
            }
            Uri uriLIZIZ = C601502Gc.LIZIZ(uri, "config", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            if (uriLIZIZ != null && (string = uriLIZIZ.toString()) != null) {
                return string;
            }
        }
        return "";
    }

    public final boolean r2(InsertCommonEntranceResponse insertCommonEntranceResponse, MusicDetailFragmentData pageData) {
        Integer numLJJLIIIJLJLI;
        int userCount;
        C05Q9 c05q9;
        MusicMultiDetail value;
        List<MusicDetail> musicList;
        int userCount2;
        MDMusic mDMusicLJJLIIIJLJLI;
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        if (((Boolean) MusicDetailCommonEntranceCell.LIZ.getValue()).booleanValue() && insertCommonEntranceResponse != null && this.s == null && (numLJJLIIIJLJLI = insertCommonEntranceResponse.LJJLIIIJLJLI()) != null && numLJJLIIIJLJLI.intValue() == 9) {
            MusicDetail value2 = this.g.f.getValue();
            if (value2 != null && (mDMusicLJJLIIIJLJLI = value2.LJJLIIIJLJLI()) != null) {
                userCount = mDMusicLJJLIIIJLJLI.getUserCount();
            } else {
                userCount = 0;
            }
            if (pageData.isMultiDetail() && (value = this.g.d.getValue()) != null && (musicList = value.getMusicList()) != null) {
                for (MusicDetail musicDetail : musicList) {
                    ClipMaterialInfo clipMaterialInfoLJJJJ = musicDetail.LJJJJ();
                    if (clipMaterialInfoLJJJJ != null) {
                        userCount2 = (int) clipMaterialInfoLJJJJ.getUseCount();
                    } else {
                        MDMusic mDMusicLJJLIIIJLJLI2 = musicDetail.LJJLIIIJLJLI();
                        if (mDMusicLJJLIIIJLJLI2 != null) {
                            userCount2 = mDMusicLJJLIIIJLJLI2.getUserCount();
                        } else {
                            userCount2 = 0;
                        }
                    }
                    if (userCount2 > userCount) {
                        userCount = userCount2;
                    }
                }
            }
            if (((Boolean) MusicOneClickFilmEntranceCell.LIZ.getValue()).booleanValue() && userCount >= 2) {
                if (((Boolean) MusicDetailCommonEntranceCellPriorityShow.LIZ.getValue()).booleanValue()) {
                    RecyclerView recyclerView = this.e;
                    RecyclerView.Adapter adapter = null;
                    if (recyclerView != null) {
                        adapter = recyclerView.getAdapter();
                    }
                    if ((adapter instanceof C05Q9) && (c05q9 = (C05Q9) adapter) != null && c05q9.getItemCount() != 0) {
                        ((ArrayList) c05q9.a).clear();
                        c05q9.notifyDataSetChanged();
                    }
                }
                String buttonText = insertCommonEntranceResponse.getButtonText();
                String title = insertCommonEntranceResponse.getTitle();
                String strLJJLIIJ = insertCommonEntranceResponse.LJJLIIJ();
                UrlModel urlModelLJJLIIIJLLLLLLLZ = insertCommonEntranceResponse.LJJLIIIJLLLLLLLZ();
                int i = this.u + 1;
                this.u = i;
                Integer numLJJLIIIJLJLI2 = insertCommonEntranceResponse.LJJLIIIJLJLI();
                this.s = numLJJLIIIJLJLI2;
                k2(urlModelLJJLIIIJLLLLLLLZ, title, strLJJLIIJ, buttonText, numLJJLIIIJLJLI2, new ALambdaS501S0200000_28(this, pageData, 56), new ALambdaS44S0301000_28(this, insertCommonEntranceResponse, pageData, i, 0));
                if (!MusicDetailEntranceCellChangeScroll.LIZ()) {
                    Integer num = this.s;
                    Intrinsics.checkNotNull(num);
                    p2("trends_page_mimic_entrance_show", pageData, num.intValue(), i, MapsKt__MapsKt.emptyMap());
                }
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x023a  */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(com.ss.android.ugc.aweme.music.model.MusicInterestData r37, final com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData r38) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1096
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.music.v2.ui.MusicDetailInterestViewHolder.h2(com.ss.android.ugc.aweme.music.model.MusicInterestData, com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData):void");
    }

    public static final void l2(MusicDetailInterestViewHolder musicDetailInterestViewHolder, MusicDetailFragmentData musicDetailFragmentData, int i) {
        musicDetailInterestViewHolder.p2("trends_page_mimic_entrance_show", musicDetailFragmentData, 7, i, MapsKt__MapsKt.mapOf(TuplesKt.to("mv_id", musicDetailInterestViewHolder.n), TuplesKt.to("jianying_mv_id", musicDetailInterestViewHolder.n)));
    }

    public MusicDetailInterestViewHolder(Context context, ViewModelProvider viewModelProvider, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModelProvider, "viewModelProvider");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        super(linearLayout);
        this.a = context;
        this.b = lifecycleOwner;
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.LinearLayout");
        this.c = (LinearLayout) view;
        this.g = (MusicDetailViewModel) viewModelProvider.get(MusicDetailViewModel.class);
        this.h = (MusicInterestViewModel) viewModelProvider.get(MusicInterestViewModel.class);
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(438));
        this.f11416t = true;
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 465));
    }

    public static final void j2(MusicDetailInterestViewHolder musicDetailInterestViewHolder, InteractStickerStruct interactStickerStruct, MusicDetailFragmentData musicDetailFragmentData, int i) {
        String str;
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("material_flash_mob_id", musicDetailInterestViewHolder.q);
        FlashMobInfoStruct flashMobInfoStruct = interactStickerStruct.flashMobInfo;
        if (flashMobInfoStruct != null) {
            str = flashMobInfoStruct.text;
        } else {
            str = null;
        }
        pairArr[1] = TuplesKt.to("material_flash_mob_title", str);
        musicDetailInterestViewHolder.p2("trends_page_mimic_entrance_show", musicDetailFragmentData, 5, i, MapsKt__MapsKt.mapOf(pairArr));
    }

    public static Map m2(MusicDetailFragmentData musicDetailFragmentData, MaterialStruct materialStruct, String str, String str2) {
        String string;
        Pair[] pairArr = new Pair[12];
        pairArr[0] = TuplesKt.to("group_id", musicDetailFragmentData.getAwemeId());
        pairArr[1] = TuplesKt.to("enter_from_button", "music_cell");
        pairArr[2] = TuplesKt.to("enter_method", "jianying_mv_try");
        pairArr[3] = TuplesKt.to("shoot_enter_method", "jianying_mv_try");
        pairArr[4] = TuplesKt.to("show_type", "jianying");
        pairArr[5] = TuplesKt.to("page_name", "single_song");
        pairArr[6] = TuplesKt.to("music_id", musicDetailFragmentData.getMusicId());
        Long ugId = musicDetailFragmentData.getUgId();
        if (ugId != null) {
            string = ugId.toString();
        } else {
            string = null;
        }
        pairArr[7] = TuplesKt.to("ugid", string);
        pairArr[8] = TuplesKt.to("page_type", str);
        pairArr[9] = TuplesKt.to("jianying_mv_id", materialStruct.LJFF());
        pairArr[10] = TuplesKt.to("jianying_mv_name", materialStruct.LJIIJJI());
        pairArr[11] = TuplesKt.to("btn_name", str2);
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    public final void p2(String str, MusicDetailFragmentData musicDetailFragmentData, int i, int i2, Map<String, String> map) {
        MusicDetailInterestViewHolder$mobEntranceAction$1 musicDetailInterestViewHolder$mobEntranceAction$1 = new MusicDetailInterestViewHolder$mobEntranceAction$1(this, str, musicDetailFragmentData, musicDetailFragmentData.getAweme(), i, i2, map, null);
        KProperty<Object>[] kPropertyArr = CoroutinesUtilsKt.LIZ;
        CoroutinesUtilsKt.LJIIIZ(null, musicDetailInterestViewHolder$mobEntranceAction$1);
    }

    public static final void i2(MusicDetailInterestViewHolder musicDetailInterestViewHolder, MusicDetailFragmentData musicDetailFragmentData, int i, String str, int i2) {
        musicDetailInterestViewHolder.p2("trends_page_mimic_entrance_show", musicDetailFragmentData, i, i2, MapsKt__MapsKt.mapOf(TuplesKt.to("prop_id", musicDetailInterestViewHolder.o), TuplesKt.to("is_sticker_aigc", str)));
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0182  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k2(com.ss.android.ugc.aweme.base.model.UrlModel r25, java.lang.String r26, java.lang.String r27, java.lang.String r28, java.lang.Integer r29, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r30, final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r31) {
        /*
            Method dump skipped, instructions count: 920
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.music.v2.ui.MusicDetailInterestViewHolder.k2(com.ss.android.ugc.aweme.base.model.UrlModel, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1):void");
    }
}
