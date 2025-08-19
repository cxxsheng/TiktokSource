package com.ss.android.ugc.aweme.school.api;

import X.C2025707ps;
import X.InterfaceC1080690e7U;
import X.InterfaceC19348210g1;
import X.InterfaceC21598119Xs;
import X.InterfaceC296260Bcb;
import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import androidx.lifecycle.LiveData;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;

/* loaded from: classes18.dex */
public interface ISchoolService {
    boolean LIZ();

    int LIZIZ();

    void LIZJ(InterfaceC296260Bcb interfaceC296260Bcb, String str, Activity activity, String str2);

    InterfaceC19348210g1 LIZLLL();

    void LJ(Aweme aweme, C2025707ps c2025707ps, Function2<? super String, ? super String, Unit> function2);

    String LJFF(Aweme aweme);

    void LJI(int i);

    boolean LJII(Activity activity);

    boolean LJIIIIZZ(Aweme aweme, String str);

    Object LJIIIZ(InterfaceC21598119Xs interfaceC21598119Xs, ViewGroup viewGroup, String str, Activity activity);

    IInterceptor LJIIJ();

    void LJIIJJI(int i, String str, String str2);

    boolean LJIIL(Aweme aweme);

    int LJIILIIL();

    boolean LJIILJJIL(Aweme aweme);

    boolean LJIILL();

    QArchLiveData<Boolean> LJIILLIIL();

    InterfaceC1080690e7U LJIIZILJ();

    boolean LJIJ(Context context, String str, Integer num, Aweme aweme, InterceptVerifyType interceptVerifyType);

    void LJIJI(Activity activity, String str, String str2, String str3, String str4, String str5);

    void LJIJJ(Aweme aweme, String str, Function2<? super String, ? super String, Unit> function2);

    boolean LJIJJLI(Context context, Aweme aweme, Integer num, String str);

    void addSchoolDetailParams(String str, Function2<? super String, ? super String, Unit> function2);

    SchoolConfig getSchoolConfig();

    void openSchoolVerify(SchoolParams schoolParams);

    LiveData<Boolean> schoolVerifyState();

    boolean shouldShowSchoolDaily();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class InterceptVerifyType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ InterceptVerifyType[] $VALUES;
        public static final InterceptVerifyType CLICK_COMMENT;
        public static final InterceptVerifyType DIGG;
        public static final InterceptVerifyType SEND_COMMENT;

        public static EnumEntries<InterceptVerifyType> getEntries() {
            return $ENTRIES;
        }

        public static InterceptVerifyType[] values() {
            return (InterceptVerifyType[]) $VALUES.clone();
        }

        static {
            InterceptVerifyType interceptVerifyType = new InterceptVerifyType("DIGG", 0);
            DIGG = interceptVerifyType;
            InterceptVerifyType interceptVerifyType2 = new InterceptVerifyType("CLICK_COMMENT", 1);
            CLICK_COMMENT = interceptVerifyType2;
            InterceptVerifyType interceptVerifyType3 = new InterceptVerifyType("SEND_COMMENT", 2);
            SEND_COMMENT = interceptVerifyType3;
            InterceptVerifyType[] interceptVerifyTypeArr = {interceptVerifyType, interceptVerifyType2, interceptVerifyType3};
            $VALUES = interceptVerifyTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(interceptVerifyTypeArr);
        }

        public static InterceptVerifyType valueOf(String str) {
            return (InterceptVerifyType) Enum.valueOf(InterceptVerifyType.class, str);
        }

        public InterceptVerifyType(String str, int i) {
        }
    }
}
