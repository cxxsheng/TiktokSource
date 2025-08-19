package com.ss.android.ugc.aweme.hotspot.viewmodel;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import com.bytedance.dux.font.DuxFontHelper;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.discover.model.HotSpotCons;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.HotListStruct;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class HotSpotUtils {
    public static String LIZ = "";
    public static final Lazy LIZIZ;

    public static Typeface LIZ() {
        Object value = LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Typeface) value;
    }

    static {
        new HashMap();
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(359));
    }

    public static Typeface LIZIZ(Context context) {
        if (context == null) {
            Typeface DEFAULT = Typeface.DEFAULT;
            Intrinsics.checkNotNullExpressionValue(DEFAULT, "DEFAULT");
            return DEFAULT;
        }
        Typeface fontSync = DuxFontHelper.INSTANCE.getFontSync(context, "DouyinSansBold.otf", "dux_typeface");
        if (fontSync != null) {
            return fontSync;
        }
        Typeface DEFAULT2 = Typeface.DEFAULT;
        Intrinsics.checkNotNullExpressionValue(DEFAULT2, "DEFAULT");
        return DEFAULT2;
    }

    public static int LJFF(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.getHotSearchInfo() != null) {
            return 1;
        }
        if (aweme.getHotListStruct() != null) {
            HotListStruct hotListStruct = aweme.getHotListStruct();
            Intrinsics.checkNotNull(hotListStruct);
            int type = hotListStruct.getType();
            HotSpotCons.INSTANCE.getClass();
            if (type == HotSpotCons.LIZLLL()) {
                return 2;
            }
            if (type == HotSpotCons.LIZ()) {
                return 3;
            }
            if (type != HotSpotCons.LJ()) {
                return 1;
            }
            return 4;
        }
        return 0;
    }

    public static int LIZLLL(Aweme aweme, List list) {
        if (aweme == null) {
            return 0;
        }
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            Aweme aweme2 = (Aweme) it.next();
            if (aweme2 != null && Intrinsics.areEqual(aweme2, aweme) && TextUtils.equals(aweme2.getHotSpot(), aweme.getHotSpot()) && TextUtils.equals(aweme2.getParentHotSpot(), aweme.getParentHotSpot())) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static int LIZJ(Aweme aweme, List list) {
        String hotSpot;
        if (aweme == null || list == null) {
            return 0;
        }
        int iLIZLLL = LIZLLL(aweme, list);
        Iterator it = list.iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                Aweme aweme2 = (Aweme) it.next();
                String parentHotSpot = null;
                if (aweme2 != null) {
                    hotSpot = aweme2.getHotSpot();
                } else {
                    hotSpot = null;
                }
                if (TextUtils.equals(hotSpot, aweme.getHotSpot())) {
                    if (aweme2 != null) {
                        parentHotSpot = aweme2.getParentHotSpot();
                    }
                    if (TextUtils.equals(parentHotSpot, aweme.getParentHotSpot())) {
                        break;
                    }
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        return iLIZLLL - i;
    }

    public static CopyOnWriteArrayList LJ(List list, boolean z) {
        List<HotSearchItem> listSubList;
        if (list == null) {
            return null;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            HotSearchItem hotSearchItem = (HotSearchItem) it.next();
            CopyOnWriteArrayList<HotSearchItem> relatedWords = hotSearchItem.getRelatedWords();
            if (relatedWords != null && !relatedWords.isEmpty() && !hotSearchItem.isOtherSpot()) {
                CopyOnWriteArrayList copyOnWriteArrayList2 = new CopyOnWriteArrayList();
                CopyOnWriteArrayList<HotSearchItem> relatedWords2 = hotSearchItem.getRelatedWords();
                if (relatedWords2 != null && !relatedWords2.isEmpty()) {
                    Iterator<HotSearchItem> it2 = relatedWords2.iterator();
                    int i = 0;
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        if (TextUtils.equals(it2.next().getWord(), hotSearchItem.getWord())) {
                            if (i >= 0) {
                                List<HotSearchItem> listSubList2 = relatedWords2.subList(0, i);
                                Intrinsics.checkNotNullExpressionValue(listSubList2, "subList(...)");
                                if (i < relatedWords2.size() - 1) {
                                    listSubList = relatedWords2.subList(i + 1, relatedWords2.size());
                                } else {
                                    listSubList = null;
                                }
                                if (z && !listSubList2.isEmpty()) {
                                    for (HotSearchItem hotSearchItem2 : listSubList2) {
                                        hotSearchItem2.channelInfo = hotSearchItem.channelInfo;
                                        hotSearchItem2.setParentWord(hotSearchItem);
                                        copyOnWriteArrayList2.add(hotSearchItem2);
                                    }
                                }
                                copyOnWriteArrayList2.add(hotSearchItem);
                                if (listSubList != null && !listSubList.isEmpty()) {
                                    for (HotSearchItem hotSearchItem3 : listSubList) {
                                        hotSearchItem3.channelInfo = hotSearchItem.channelInfo;
                                        hotSearchItem3.setParentWord(hotSearchItem);
                                        copyOnWriteArrayList2.add(hotSearchItem3);
                                    }
                                }
                            }
                        } else {
                            i++;
                        }
                    }
                    copyOnWriteArrayList2.add(hotSearchItem);
                } else {
                    copyOnWriteArrayList2.add(hotSearchItem);
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList = new ArrayList();
                Iterator it3 = copyOnWriteArrayList2.iterator();
                while (it3.hasNext()) {
                    Object next = it3.next();
                    if (hashSet.add(((HotSearchItem) next).getWord())) {
                        arrayList.add(next);
                    }
                }
                copyOnWriteArrayList.addAll(arrayList);
            } else {
                copyOnWriteArrayList.add(hotSearchItem);
            }
        }
        return copyOnWriteArrayList;
    }
}
