package com.ss.android.ugc.aweme.sticker.utils;

import X.C1826740xWn;
import X.InterfaceC1826760xWp;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel;
import com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager;
import com.ss.android.ugc.aweme.sticker.mob.IStickerMob;
import com.ss.android.ugc.aweme.sticker.presenter.IStickerIconLoad;
import com.ss.android.ugc.aweme.sticker.utils.StickerIconLoadListener;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes31.dex */
public final class StickerIconLoadListener {
    public static int LIZJ;
    public static final StickerIconLoadListener LIZ = new StickerIconLoadListener();
    public static int LIZIZ = 15;
    public static final Map<String, Pair<Boolean, Long>> LIZLLL = new LinkedHashMap();

    public final void setEffectIconLoadCount(List<String> list, IStickerIconLoad stickerDataManager) {
        int size;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            String str = (String) obj;
            LIZ.getClass();
            if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) MiPushMessage.KEY_TITLE, false, 2, (Object) null)) {
                arrayList.add(obj);
            }
        }
        int size2 = arrayList.size();
        int size3 = list.size() - size2;
        int i = LIZJ;
        if (size3 < i) {
            size = list.size();
        } else {
            if (i == 0) {
                int size4 = list.size() - size2;
                i = LIZIZ;
                if (size4 < i) {
                    size = list.size();
                }
            }
            stickerDataManager.LJIILLIIL(i);
            LIZJ = stickerDataManager.LJIJI();
        }
        i = size - size2;
        stickerDataManager.LJIILLIIL(i);
        LIZJ = stickerDataManager.LJIJI();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0xWn] */
    public static C1826740xWn LIZ(final LinearLayoutManager layoutManager, final String str, final String str2, final IStickerMob iStickerMob, final IStickerIconLoad stickerDataManager) {
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        return new InterfaceC1826760xWp() { // from class: X.0xWn
            @Override // X.InterfaceC1826760xWp
            public final void LIZ(float f) {
                int i;
                String string;
                String name;
                Long id;
                if (layoutManager.findFirstVisibleItemPosition() != 0) {
                    i = 0;
                } else {
                    i = 1;
                }
                IStickerIconLoad iStickerIconLoad = stickerDataManager;
                if (iStickerIconLoad instanceof InterfaceC700130RRo) {
                    EffectCategoryModel currentCategoryModel = ((InterfaceC700130RRo) iStickerIconLoad).getCurrentCategoryModel();
                    if (currentCategoryModel == null || (string = currentCategoryModel.getKey()) == null) {
                        string = str2;
                    }
                    EffectCategoryModel currentCategoryModel2 = ((InterfaceC700130RRo) stickerDataManager).getCurrentCategoryModel();
                    if (currentCategoryModel2 == null || (name = currentCategoryModel2.getName()) == null) {
                        name = str;
                    }
                } else if (iStickerIconLoad instanceof IGenericEffectDataManager) {
                    GenericEffectCategoryModel currentCategoryModel3 = ((IGenericEffectDataManager) iStickerIconLoad).getCurrentCategoryModel();
                    if (currentCategoryModel3 == null || (id = currentCategoryModel3.getId()) == null || (string = id.toString()) == null) {
                        string = str2;
                    }
                    GenericEffectCategoryModel currentCategoryModel4 = ((IGenericEffectDataManager) stickerDataManager).getCurrentCategoryModel();
                    if (currentCategoryModel4 == null || (name = currentCategoryModel4.getName()) == null) {
                        name = str;
                    }
                } else {
                    string = null;
                    name = null;
                }
                IStickerIconLoad stickerDataManager2 = stickerDataManager;
                IStickerMob iStickerMob2 = iStickerMob;
                HashMap extraParams = MapsKt__MapsKt.hashMapOf(TuplesKt.to("category_key", String.valueOf(string)), TuplesKt.to("category_name", String.valueOf(name)), TuplesKt.to("average_duration", String.valueOf(f)), TuplesKt.to("is_first_screen", String.valueOf(i)));
                Intrinsics.checkNotNullParameter(stickerDataManager2, "stickerDataManager");
                Intrinsics.checkNotNullParameter(extraParams, "extraParams");
                if (stickerDataManager2.getEffectIconClickTime() != -1) {
                    if (iStickerMob2 != null) {
                        StickerIconLoadListener.LIZ.getClass();
                        iStickerMob2.LIZ(false, TuplesKt.to("category_name", String.valueOf(extraParams.get("category_name"))), TuplesKt.to("category_key", String.valueOf(extraParams.get("category_key"))), TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - stickerDataManager2.getEffectIconClickTime())), TuplesKt.to("average_duration", String.valueOf(extraParams.get("average_duration"))), TuplesKt.to("is_slide_panel", String.valueOf(stickerDataManager2.LJII())), TuplesKt.to("first_screen_count", String.valueOf(StickerIconLoadListener.LIZJ)), TuplesKt.to("is_first_screen", String.valueOf(extraParams.get("is_first_screen"))), TuplesKt.to("is_first_time", String.valueOf(stickerDataManager2.T1())));
                    }
                    stickerDataManager2.setEffectIconClickTime(-1L);
                    stickerDataManager2.LJJIIZ(false);
                } else if (stickerDataManager2.LJIILL() != -1) {
                    if (iStickerMob2 != null) {
                        StickerIconLoadListener.LIZ.getClass();
                        iStickerMob2.LIZ(true, TuplesKt.to("category_name", String.valueOf(extraParams.get("category_name"))), TuplesKt.to("category_key", String.valueOf(extraParams.get("category_key"))), TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - stickerDataManager2.LJIILL())), TuplesKt.to("average_duration", String.valueOf(extraParams.get("average_duration"))), TuplesKt.to("first_screen_count", String.valueOf(StickerIconLoadListener.LIZJ)), TuplesKt.to("is_first_screen", String.valueOf(extraParams.get("is_first_screen"))), TuplesKt.to("is_first_time", String.valueOf(stickerDataManager2.T1())));
                    }
                    stickerDataManager2.setEffectTabClickTime(-1L);
                }
                StickerIconLoadListener stickerIconLoadListener = StickerIconLoadListener.LIZ;
                stickerIconLoadListener.getClass();
                int i2 = StickerIconLoadListener.LIZIZ;
                stickerIconLoadListener.getClass();
                StickerIconLoadListener.LIZJ = i2;
            }
        };
    }
}
