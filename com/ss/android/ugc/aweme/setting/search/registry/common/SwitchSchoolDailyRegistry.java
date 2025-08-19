package com.ss.android.ugc.aweme.setting.search.registry.common;

import X.AbstractC761502rS;
import X.C1080600e7L;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.school.api.ISchoolService;
import com.ss.android.ugc.aweme.school.api.SchoolService;
import com.ss.android.ugc.aweme.school.service.SchoolServiceImpl;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes18.dex */
public final class SwitchSchoolDailyRegistry extends AbstractC761502rS {
    public static volatile SwitchSchoolDailyRegistry LIZLLL;
    public final String LIZJ = "switch_school_daily";

    public static SwitchSchoolDailyRegistry LJI() {
        if (LIZLLL == null) {
            synchronized (SwitchSchoolDailyRegistry.class) {
                if (LIZLLL == null) {
                    LIZLLL = new SwitchSchoolDailyRegistry();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // X.AbstractC761402rR, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        ISchoolService iSchoolServiceLJIL;
        CopyOnWriteArrayList<C1080600e7L> copyOnWriteArrayList = SchoolServiceImpl.LIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISchoolService.class, false);
        if (serviceFromMap != null) {
            iSchoolServiceLJIL = (ISchoolService) serviceFromMap;
        } else {
            iSchoolServiceLJIL = SchoolServiceImpl.LJIL();
        }
        return iSchoolServiceLJIL.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        if (SchoolService.INSTANCE.LJIILL()) {
            return "校园圈";
        }
        return BrandService.INSTANCE.getString(R.string.__res_0x7f117eef);
    }
}
