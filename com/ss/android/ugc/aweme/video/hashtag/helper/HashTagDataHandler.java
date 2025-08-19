package com.ss.android.ugc.aweme.video.hashtag.helper;

import X.C0U4F;
import X.C0U4L;
import X.C0U4O;
import X.C1346830l2k;
import X.C2317371Fga;
import X.C410370FwG;
import com.google.common.collect.Lists;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.settings.EnablePublishHotspotIconOpt;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVRecommendHashTagResponse;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class HashTagDataHandler {
    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final List<C0U4F> LIZ(List<? extends C0U4F> sugList) {
        Intrinsics.checkNotNullParameter(sugList, "sugList");
        ArrayList arrayListNewArrayList = Lists.newArrayList(Lists.LIZIZ(((C0U4O) C2317371Fga.LJIL).LIZ.LIZ(null), new C1346830l2k()));
        if (C410370FwG.LIZ(arrayListNewArrayList)) {
            return sugList;
        }
        for (C0U4F c0u4f : sugList) {
            Iterator it = arrayListNewArrayList.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(c0u4f.LIZ.challengeName, ((AVChallenge) it.next()).challengeName)) {
                    c0u4f.LIZLLL |= 4;
                }
            }
        }
        return sugList;
    }

    @JvmStatic
    public static final List<C0U4F> LIZIZ(AVRecommendHashTagResponse aVRecommendHashTagResponse) {
        List<C0U4L> listLIZ;
        boolean z;
        LinkedList linkedList = new LinkedList();
        List<AVChallenge> listSubList = null;
        if (aVRecommendHashTagResponse != null) {
            boolean zLIZLLL = aVRecommendHashTagResponse.LIZLLL();
            boolean zLJ = aVRecommendHashTagResponse.LJ();
            int iLJFF = aVRecommendHashTagResponse.LJFF();
            listLIZ = aVRecommendHashTagResponse.LIZ();
            new ArrayList();
            if (zLIZLLL) {
                listSubList = Lists.newArrayList(Lists.LIZIZ(((C0U4O) C2317371Fga.LJIL).LIZ.LIZ(null), new C1346830l2k()));
            } else if (zLJ && iLJFF > 0) {
                ArrayList arrayListNewArrayList = Lists.newArrayList(Lists.LIZIZ(((C0U4O) C2317371Fga.LJIL).LIZ.LIZ(Boolean.TRUE), new C1346830l2k()));
                if (iLJFF > arrayListNewArrayList.size()) {
                    iLJFF = arrayListNewArrayList.size();
                }
                listSubList = arrayListNewArrayList.subList(0, iLJFF);
            }
        } else {
            listLIZ = null;
        }
        if (listSubList != null && !listSubList.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (!z && listSubList != null) {
            for (AVChallenge aVChallenge : listSubList) {
                C0U4F c0u4f = new C0U4F();
                c0u4f.LIZIZ = 2;
                c0u4f.LJII = "history";
                c0u4f.LIZ = aVChallenge;
                c0u4f.LJ = R.drawable.__res_0x7f08334b;
                c0u4f.LIZLLL |= 4;
                c0u4f.LJFF = true;
                linkedList.add(c0u4f);
            }
        }
        if (listLIZ != null && !listLIZ.isEmpty()) {
            HashSet hashSet = new HashSet();
            if (listSubList != null) {
                Iterator it = listSubList.iterator();
                while (it.hasNext()) {
                    hashSet.add(((AVChallenge) it.next()).challengeName);
                }
            }
            for (C0U4L c0u4l : listLIZ) {
                if (!hashSet.contains(c0u4l.LIZJ.challengeName)) {
                    C0U4F c0u4f2 = new C0U4F();
                    c0u4f2.LIZJ = c0u4l.LIZLLL;
                    c0u4f2.LIZIZ = 2;
                    int i = c0u4l.LIZ;
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    if (i != 4) {
                                        c0u4f2.LJII = "others";
                                    } else {
                                        c0u4f2.LJII = "history";
                                    }
                                } else {
                                    c0u4f2.LJII = "hot";
                                }
                            } else {
                                c0u4f2.LJII = "commercial";
                            }
                        } else {
                            c0u4f2.LJII = "new";
                        }
                    } else {
                        c0u4f2.LJII = "recommendation";
                    }
                    c0u4f2.LIZ = c0u4l.LIZJ;
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    c0u4f2.LJ = -1;
                                } else if (!((Boolean) EnablePublishHotspotIconOpt.LIZ.getValue()).booleanValue()) {
                                    c0u4f2.LJ = R.drawable.__res_0x7f082a27;
                                } else {
                                    c0u4f2.LJ = -2;
                                }
                            } else {
                                c0u4f2.LJ = R.drawable.__res_0x7f08334b;
                            }
                        } else {
                            c0u4f2.LJ = R.drawable.__res_0x7f08334e;
                        }
                    } else {
                        c0u4f2.LJ = R.drawable.__res_0x7f083352;
                    }
                    c0u4f2.LJI = c0u4l.LJ;
                    if (c0u4l.LIZIZ > linkedList.size()) {
                        linkedList.add(c0u4f2);
                    } else {
                        int i2 = c0u4l.LIZIZ;
                        if (i2 < 0) {
                            linkedList.add(0, c0u4f2);
                        } else {
                            linkedList.add(i2, c0u4f2);
                        }
                    }
                }
            }
        }
        return linkedList;
    }
}
