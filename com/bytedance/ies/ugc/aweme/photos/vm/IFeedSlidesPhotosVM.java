package com.bytedance.ies.ugc.aweme.photos.vm;

import X.C1657820t8L;
import X.C1660520tCh;
import X.C1662680tGB;
import X.InterfaceC1657260t7R;
import android.view.View;
import com.bytedance.android.horizon.vm.HorizonLiveData;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import java.util.Set;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes28.dex */
public interface IFeedSlidesPhotosVM {
    C1657820t8L D31();

    C1657820t8L DF0();

    boolean EE0();

    void ET(int i);

    void EW0(Set<Integer> set, boolean z);

    void Eo0(boolean z);

    void Fe1(InterfaceC1657260t7R interfaceC1657260t7R);

    void Fi0();

    void GC0(boolean z, boolean z2);

    C1657820t8L GJ();

    C1657820t8L HH();

    C1657820t8L Hf0();

    void Hy();

    void IH(int i, boolean z);

    void K70(boolean z, boolean z2);

    void N60(Function0<C1660520tCh> function0);

    C1657820t8L NK0();

    C1657820t8L Nn();

    void QW(boolean z, boolean z2);

    void RV(int i, boolean z);

    void Ry(C1662680tGB c1662680tGB);

    C1657820t8L UE0();

    void Vp(boolean z, boolean z2);

    C1657820t8L Wh0();

    boolean X71();

    IFeedSlidesPhotosVM XC0();

    void b81(boolean z, boolean z2);

    C1657820t8L bh0();

    void cC(boolean z, boolean z2);

    C1657820t8L dO();

    void ex();

    Pair<String, Boolean> f80();

    void fd0();

    C1657820t8L gQ0();

    boolean gb1();

    View getFeedHolderRootView();

    C1660520tCh getHorizonPlayInfo();

    Function0<Integer> getPinchDeltaPivotY();

    void h30(Function0<Boolean> function0);

    HorizonLiveData<Boolean> isDragging();

    void k21(ICommonHorizonView iCommonHorizonView, boolean z);

    void le0(Function0<? extends IFeedSlidesPhotosVM> function0);

    C1657820t8L lp0();

    void onScaleChangeEvent(PhotoScaleMoment photoScaleMoment, boolean z);

    C1657820t8L pT0();

    C1657820t8L pe1();

    void setHolderRootView(View view);

    void sj1(Pair<String, Boolean> pair);

    C1657820t8L t41();

    C1657820t8L wC();

    void x40(boolean z);

    C1657820t8L xZ();

    void xz0(String str, boolean z);

    void yA(boolean z, boolean z2);

    void yB(boolean z, boolean z2);

    Function0<Boolean> yJ0();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PhotoScaleMoment {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PhotoScaleMoment[] $VALUES;
        public static final PhotoScaleMoment AFTER_PAUSE;
        public static final PhotoScaleMoment AFTER_RESUME;
        public static final PhotoScaleMoment BEFORE_PAUSE;
        public static final PhotoScaleMoment BEFORE_RESUME;

        public static EnumEntries<PhotoScaleMoment> getEntries() {
            return $ENTRIES;
        }

        public static PhotoScaleMoment[] values() {
            return (PhotoScaleMoment[]) $VALUES.clone();
        }

        static {
            PhotoScaleMoment photoScaleMoment = new PhotoScaleMoment("BEFORE_PAUSE", 0);
            BEFORE_PAUSE = photoScaleMoment;
            PhotoScaleMoment photoScaleMoment2 = new PhotoScaleMoment("AFTER_PAUSE", 1);
            AFTER_PAUSE = photoScaleMoment2;
            PhotoScaleMoment photoScaleMoment3 = new PhotoScaleMoment("BEFORE_RESUME", 2);
            BEFORE_RESUME = photoScaleMoment3;
            PhotoScaleMoment photoScaleMoment4 = new PhotoScaleMoment("AFTER_RESUME", 3);
            AFTER_RESUME = photoScaleMoment4;
            PhotoScaleMoment[] photoScaleMomentArr = {photoScaleMoment, photoScaleMoment2, photoScaleMoment3, photoScaleMoment4};
            $VALUES = photoScaleMomentArr;
            $ENTRIES = EnumEntriesKt.enumEntries(photoScaleMomentArr);
        }

        public static PhotoScaleMoment valueOf(String str) {
            return (PhotoScaleMoment) Enum.valueOf(PhotoScaleMoment.class, str);
        }

        public PhotoScaleMoment(String str, int i) {
        }
    }
}
