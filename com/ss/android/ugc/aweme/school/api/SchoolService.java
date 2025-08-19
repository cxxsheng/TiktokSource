package com.ss.android.ugc.aweme.school.api;

import X.C1080600e7L;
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
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.school.api.ISchoolService;
import com.ss.android.ugc.aweme.school.service.SchoolServiceImpl;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class SchoolService implements ISchoolService {
    public static final SchoolService INSTANCE = new SchoolService();
    public final /* synthetic */ ISchoolService LIZ;

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public final boolean LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public final int LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public final void LIZJ(InterfaceC296260Bcb interfaceC296260Bcb, String from, Activity activity, String schoolId) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(schoolId, "schoolId");
        this.LIZ.LIZJ(interfaceC296260Bcb, from, activity, schoolId);
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public final InterfaceC19348210g1 LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public final void LJ(Aweme aweme, C2025707ps c2025707ps, Function2<? super String, ? super String, Unit> builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LIZ.LJ(aweme, c2025707ps, builder);
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public final String LJFF(Aweme aweme) {
        return this.LIZ.LJFF(aweme);
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public final void LJI(int i) {
        this.LIZ.LJI(i);
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public final boolean LJII(Activity activity) {
        return this.LIZ.LJII(activity);
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public final boolean LJIIIIZZ(Aweme aweme, String str) {
        return this.LIZ.LJIIIIZZ(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public final Object LJIIIZ(InterfaceC21598119Xs interfaceC21598119Xs, ViewGroup parent, String str, Activity activity) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return this.LIZ.LJIIIZ(interfaceC21598119Xs, parent, str, activity);
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public final IInterceptor LJIIJ() {
        return this.LIZ.LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public final void LJIIJJI(int i, String str, String str2) {
        this.LIZ.LJIIJJI(i, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public final boolean LJIIL(Aweme aweme) {
        return this.LIZ.LJIIL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public final int LJIILIIL() {
        return this.LIZ.LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public final boolean LJIILJJIL(Aweme aweme) {
        return this.LIZ.LJIILJJIL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public final boolean LJIILL() {
        return this.LIZ.LJIILL();
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public final QArchLiveData<Boolean> LJIILLIIL() {
        return this.LIZ.LJIILLIIL();
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public final InterfaceC1080690e7U LJIIZILJ() {
        return this.LIZ.LJIIZILJ();
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public final boolean LJIJ(Context context, String str, Integer num, Aweme aweme, ISchoolService.InterceptVerifyType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return this.LIZ.LJIJ(context, str, num, aweme, type);
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public final void LJIJI(Activity activity, String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ.LJIJI(activity, str, str2, str3, str4, str5);
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public final void LJIJJ(Aweme aweme, String str, Function2<? super String, ? super String, Unit> builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LIZ.LJIJJ(aweme, str, builder);
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public final boolean LJIJJLI(Context context, Aweme aweme, Integer num, String str) {
        return this.LIZ.LJIJJLI(context, aweme, num, str);
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public void addSchoolDetailParams(String str, Function2<? super String, ? super String, Unit> builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LIZ.addSchoolDetailParams(str, builder);
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public SchoolConfig getSchoolConfig() {
        return this.LIZ.getSchoolConfig();
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public void openSchoolVerify(SchoolParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ.openSchoolVerify(params);
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public LiveData<Boolean> schoolVerifyState() {
        return this.LIZ.schoolVerifyState();
    }

    @Override // com.ss.android.ugc.aweme.school.api.ISchoolService
    public boolean shouldShowSchoolDaily() {
        return this.LIZ.shouldShowSchoolDaily();
    }

    public SchoolService() {
        ISchoolService iSchoolServiceLJIL;
        CopyOnWriteArrayList<C1080600e7L> copyOnWriteArrayList = SchoolServiceImpl.LIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISchoolService.class, false);
        if (serviceFromMap != null) {
            iSchoolServiceLJIL = (ISchoolService) serviceFromMap;
        } else {
            iSchoolServiceLJIL = SchoolServiceImpl.LJIL();
        }
        this.LIZ = iSchoolServiceLJIL;
    }
}
