package com.ss.android.ugc.aweme.familiar;

import X.C2255171D8m;
import X.C2268221DjV;
import X.C685330Qng;
import X.C689190Qtu;
import X.C739390Ssg;
import X.C765500Tth;
import X.InterfaceC689180Qtt;
import Y.AComparatorS799S0100000_16;
import android.app.Activity;
import android.os.Vibrator;
import android.text.TextUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.port.internal.IAVInternalFamiliarUtil;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.ugc.aweme.commerce.CommerceModel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS429S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class FamiliarRecordPageUtil implements InterfaceC689180Qtt, IAVInternalFamiliarUtil {
    public static final FamiliarRecordPageUtil LIZJ = new FamiliarRecordPageUtil();
    public static final String LIZLLL = C739390Ssg.LIZJ(R.string.__res_0x7f117445);
    public static final String LJ;
    public static final String LJFF;
    public static final String LJI;
    public static final String LJII;
    public static final String LJIIIIZZ;
    public static final String LJIIIZ;
    public static final String LJIIJ;
    public static final String LJIIJJI;
    public static final String LJIIL;
    public static final String LJIILIIL;
    public static final String LJIILJJIL;
    public static final String LJIILL;
    public static final String LJIILLIIL;
    public static final String LJIIZILJ;
    public static final String LJIJ;
    public static final String LJIJI;
    public static final String[] LJIJJ;
    public static final String[] LJIJJLI;
    public static final ArrayList<String> LJIL;
    public static final Lazy LJJ;
    public final /* synthetic */ InterfaceC689180Qtt LIZ;
    public final /* synthetic */ IAVInternalFamiliarUtil LIZIZ;

    public static boolean LJIIIIZZ(int i) {
        return i == 0 || i == 8 || i == 10 || i == 14 || i == 11 || i == 1 || i == 15 || i == 4;
    }

    @JvmStatic
    public static final boolean LJIIIZ(int i) {
        return i == 3 || i == 4 || i == 8 || i == 14 || i == 17;
    }

    @Override // com.ss.android.ugc.aweme.port.internal.IAVInternalFamiliarUtil
    public final IFamiliarToolsServiceProxy LIZ() {
        return this.LIZIZ.LIZ();
    }

    @Override // X.InterfaceC689180Qtt
    public final boolean LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // X.InterfaceC689180Qtt
    public final boolean LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // X.InterfaceC689180Qtt
    public final void LIZLLL(Activity activity, Pair<String, String>[] mobParam) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
        this.LIZ.LIZLLL(activity, mobParam);
    }

    @Override // com.ss.android.ugc.aweme.port.internal.IAVInternalFamiliarUtil
    public final boolean LJ(List<? extends AVChallenge> list, ChallengeCenter challengeCenter, CommerceModel commerceModel) {
        return this.LIZIZ.LJ(list, challengeCenter, commerceModel);
    }

    @Override // X.InterfaceC689180Qtt
    public final void beginSection(String sectionName) {
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        this.LIZ.beginSection(sectionName);
    }

    @Override // X.InterfaceC689180Qtt
    public final void endSection() {
        this.LIZ.endSection();
    }

    public FamiliarRecordPageUtil() {
        IAVInternalFamiliarUtil iAVInternalFamiliarUtil = C689190Qtu.LIZ;
        Intrinsics.checkNotNullExpressionValue(iAVInternalFamiliarUtil, "access$getInternalFamiliarUtil$p(...)");
        iAVInternalFamiliarUtil.LIZ().LJFF();
        this.LIZ = C2255171D8m.LIZ;
        this.LIZIZ = iAVInternalFamiliarUtil;
    }

    public static String LJII() {
        String stringValue = SettingsManager.getInstance().getStringValue("text_record_tab_name", "文字");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        if (stringValue.length() == 0) {
            String string = C2268221DjV.LIZIZ().getString(R.string.__res_0x7f11744e);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        return stringValue;
    }

    static {
        String strLIZJ = C739390Ssg.LIZJ(R.string.__res_0x7f11744f);
        LJ = strLIZJ;
        LJFF = C739390Ssg.LIZJ(R.string.__res_0x7f11742f);
        LJI = C739390Ssg.LIZJ(R.string.__res_0x7f11743f);
        LJII = C739390Ssg.LIZJ(R.string.__res_0x7f117428);
        LJIIIIZZ = C739390Ssg.LIZJ(R.string.__res_0x7f11744a);
        LJIIIZ = C739390Ssg.LIZJ(R.string.__res_0x7f117443);
        LJIIJ = C739390Ssg.LIZJ(R.string.__res_0x7f117445);
        String strLIZJ2 = C739390Ssg.LIZJ(R.string.__res_0x7f110e56);
        LJIIJJI = strLIZJ2;
        C739390Ssg.LIZJ(R.string.__res_0x7f110e5a);
        String strLIZJ3 = C739390Ssg.LIZJ(R.string.__res_0x7f11743c);
        LJIIL = strLIZJ3;
        String strLIZJ4 = C739390Ssg.LIZJ(R.string.__res_0x7f117423);
        LJIILIIL = strLIZJ4;
        LJIILJJIL = C739390Ssg.LIZJ(R.string.__res_0x7f117451);
        String strLIZJ5 = C739390Ssg.LIZJ(R.string.__res_0x7f11743a);
        LJIILL = strLIZJ5;
        LJIILLIIL = C739390Ssg.LIZJ(R.string.__res_0x7f11744d);
        LJIIZILJ = C739390Ssg.LIZJ(R.string.__res_0x7f117446);
        LJIJ = C739390Ssg.LIZJ(R.string.__res_0x7f11742a);
        LJIJI = C739390Ssg.LIZJ(R.string.__res_0x7f117429);
        CameraShootMode cameraShootMode = CameraShootMode.SHOOT_MODE_INSPIRE;
        LJIJJ = new String[]{C739390Ssg.LIZJ(R.string.__res_0x7f11744f), C739390Ssg.LIZJ(R.string.__res_0x7f112dbe), C739390Ssg.LIZJ(R.string.__res_0x7f11743c), C739390Ssg.LIZJ(R.string.__res_0x7f117423), C739390Ssg.LIZJ(R.string.__res_0x7f117451), C739390Ssg.LIZJ(R.string.__res_0x7f110e56), C739390Ssg.LIZJ(R.string.__res_0x7f110e5a), C739390Ssg.LIZJ(R.string.__res_0x7f11743f), cameraShootMode.getUiTag(), C739390Ssg.LIZJ(R.string.__res_0x7f11749d), C739390Ssg.LIZJ(R.string.__res_0x7f11749e)};
        LJIJJLI = new String[]{C739390Ssg.LIZJ(R.string.__res_0x7f11742f), C739390Ssg.LIZJ(R.string.__res_0x7f11744a), C739390Ssg.LIZJ(R.string.__res_0x7f117428), C739390Ssg.LIZJ(R.string.__res_0x7f11742a), C739390Ssg.LIZJ(R.string.__res_0x7f117429)};
        LJIL = CollectionsKt__CollectionsKt.arrayListOf(strLIZJ, strLIZJ3, strLIZJ2, strLIZJ5, strLIZJ4, cameraShootMode.getUiTag());
        LJJ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(221));
    }

    @JvmStatic
    public static final boolean LJIIL(CharSequence charSequence) {
        for (String str : LJIJJ) {
            if (TextUtils.equals(charSequence, str)) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJIILIIL(CharSequence charSequence) {
        for (String str : LJIJJLI) {
            if (TextUtils.equals(charSequence, str)) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final void LJIIZILJ(long j) {
        Object systemService = C765500Tth.LIZIZ().getSystemService("vibrator");
        if (systemService == null) {
            return;
        }
        ((Vibrator) systemService).vibrate(j);
    }

    @JvmStatic
    public static final String LJI(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        int i = shortVideoContext.x2;
        if (i != 8) {
            if (i != 14) {
                if (i != 10) {
                    if (i != 11) {
                        return "";
                    }
                    return "video_60";
                }
                return "video_15";
            }
            return "video_180";
        }
        return UGCMonitor.TYPE_VIDEO;
    }

    @JvmStatic
    public static final boolean LJIIJ(String tabName) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        if (!Intrinsics.areEqual(tabName, LIZLLL) && !Intrinsics.areEqual(tabName, LJ) && !Intrinsics.areEqual(tabName, LJFF) && !Intrinsics.areEqual(tabName, LJI) && !Intrinsics.areEqual(tabName, LJIIZILJ)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJIIJJI(String tabName) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        if (!Intrinsics.areEqual(tabName, LJIIIIZZ) && !Intrinsics.areEqual(tabName, C739390Ssg.LIZJ(R.string.__res_0x7f117428)) && !Intrinsics.areEqual(tabName, C739390Ssg.LIZJ(R.string.__res_0x7f11742a)) && !Intrinsics.areEqual(tabName, C739390Ssg.LIZJ(R.string.__res_0x7f117429))) {
            return false;
        }
        return true;
    }

    public static boolean LJIILJJIL(String str) {
        if (str == null) {
            return false;
        }
        if (!Intrinsics.areEqual(str, C739390Ssg.LIZJ(R.string.__res_0x7f11743e)) && !Intrinsics.areEqual(str, C739390Ssg.LIZJ(R.string.__res_0x7f11744a)) && !Intrinsics.areEqual(str, C739390Ssg.LIZJ(R.string.__res_0x7f117426)) && !Intrinsics.areEqual(str, C739390Ssg.LIZJ(R.string.__res_0x7f117428)) && !Intrinsics.areEqual(str, C739390Ssg.LIZJ(R.string.__res_0x7f11742a)) && !Intrinsics.areEqual(str, C739390Ssg.LIZJ(R.string.__res_0x7f117429)) && !Intrinsics.areEqual(str, C739390Ssg.LIZJ(R.string.__res_0x7f11742f)) && !Intrinsics.areEqual(str, LJIIIZ) && !Intrinsics.areEqual(str, LIZLLL) && !Intrinsics.areEqual(str, C739390Ssg.LIZJ(R.string.__res_0x7f117439)) && !Intrinsics.areEqual(str, C739390Ssg.LIZJ(R.string.__res_0x7f11742b)) && !Intrinsics.areEqual(str, LJIIZILJ)) {
            return false;
        }
        return true;
    }

    public static String LJIILL(Integer num) {
        if (num != null) {
            num.intValue();
            if (num.intValue() == 3) {
                return LIZLLL;
            }
            if (num.intValue() == 4) {
                return LJ;
            }
            if (num.intValue() == 8) {
                return LJFF;
            }
            if (num.intValue() == 14) {
                return LJI;
            }
            if (num.intValue() == 6) {
                return LJII;
            }
            if (num.intValue() == 12) {
                return LJIIIIZZ;
            }
            if (num.intValue() == 11) {
                return LJIIJJI;
            }
            if (num.intValue() == 5) {
                return LJIIL;
            }
            if (num.intValue() == 2) {
                return LJIILL;
            }
            if (num.intValue() == 13) {
                return LJIILLIIL;
            }
            if (num.intValue() == 17) {
                return LJIIZILJ;
            }
            if (num.intValue() == 7) {
                return LJIJ;
            }
            if (num.intValue() == 16) {
                return LJIJI;
            }
            if (num.intValue() == 10) {
                return LJIILJJIL;
            }
            if (num.intValue() == 18) {
                return LJIILIIL;
            }
            if (num.intValue() == 19) {
                return CameraShootMode.SHOOT_MODE_INSPIRE.getUiTag();
            }
            if (num.intValue() == 20) {
                return CameraShootMode.SHOOT_MODE_CREATION_ALBUM.getUiTag();
            }
            if (num.intValue() == 21) {
                return CameraShootMode.SHOOT_MODE_STORY_TEXT.getUiTag();
            }
            return null;
        }
        return null;
    }

    public static Integer LJIILLIIL(String str) {
        if (str == null) {
            return null;
        }
        if (!Intrinsics.areEqual(str, LJIIJ) && !Intrinsics.areEqual(str, LIZLLL)) {
            if (Intrinsics.areEqual(str, LJ)) {
                return 4;
            }
            if (!Intrinsics.areEqual(str, LJIIIZ) && !Intrinsics.areEqual(str, LJFF)) {
                if (Intrinsics.areEqual(str, LJI)) {
                    return 14;
                }
                if (Intrinsics.areEqual(str, LJII)) {
                    return 6;
                }
                if (Intrinsics.areEqual(str, LJIIIIZZ)) {
                    return 12;
                }
                if (Intrinsics.areEqual(str, LJIIJJI)) {
                    return 11;
                }
                if (Intrinsics.areEqual(str, LJIIL)) {
                    return 5;
                }
                if (Intrinsics.areEqual(str, LJIILL)) {
                    return 2;
                }
                if (Intrinsics.areEqual(str, LJIILLIIL)) {
                    return 13;
                }
                if (Intrinsics.areEqual(str, LJIIZILJ)) {
                    return 17;
                }
                if (Intrinsics.areEqual(str, LJIJ)) {
                    return 7;
                }
                if (Intrinsics.areEqual(str, LJIJI)) {
                    return 16;
                }
                if (Intrinsics.areEqual(str, LJIILJJIL)) {
                    return 10;
                }
                if (Intrinsics.areEqual(str, LJIILIIL)) {
                    return 18;
                }
                if (!Intrinsics.areEqual(str, CameraShootMode.SHOOT_MODE_INSPIRE.getUiTag())) {
                    return null;
                }
                return 19;
            }
            return 8;
        }
        return 3;
    }

    @JvmStatic
    public static final List LJFF(int i, List originItems) {
        Intrinsics.checkNotNullParameter(originItems, "originItems");
        LIZJ.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = originItems.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        if (!LIZJ.LIZIZ()) {
            return arrayList;
        }
        Collections.sort(arrayList, new AComparatorS799S0100000_16((Function2) AFLambdaS429S0000000_16.get$arr$(4), 0));
        if (i > 2 && i < arrayList.size()) {
            int i2 = i - 1;
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            int size = arrayList.size() - i2;
            int size2 = arrayList.size() - 1;
            if (size2 >= 0) {
                while (true) {
                    int i3 = size2 - 1;
                    C685330Qng c685330Qng = (C685330Qng) arrayList.get(size2);
                    if (!c685330Qng.f2041m) {
                        arrayList2.add(0, c685330Qng);
                    } else {
                        if (size2 < i2 && arrayList3.size() == size) {
                            break;
                        }
                        arrayList3.add(0, c685330Qng);
                    }
                    arrayList.remove(size2);
                    if (i3 < 0) {
                        break;
                    }
                    size2 = i3;
                }
            }
            arrayList.addAll(arrayList2);
            arrayList.addAll(arrayList3);
            int size3 = arrayList.size() - 1;
            if (size3 >= 0) {
                while (true) {
                    int i4 = size3 - 1;
                    ((C685330Qng) arrayList.get(size3)).b = size3;
                    if (i4 < 0) {
                        break;
                    }
                    size3 = i4;
                }
            }
        }
        return arrayList;
    }
}
