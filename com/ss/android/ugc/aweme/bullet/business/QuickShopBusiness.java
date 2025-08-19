package com.ss.android.ugc.aweme.bullet.business;

import X.C1549160qJ5;
import android.text.TextUtils;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.zhima.BulletBusinessService;
import com.ss.android.ugc.aweme.zhima.IBulletBusiness;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class QuickShopBusiness extends BulletBusinessService.Business {
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;

    public final boolean LJIIIZ() {
        ISchemaModel kitModel = this.LIZ.getKitModel();
        if (!(kitModel instanceof C1549160qJ5)) {
            return false;
        }
        C1549160qJ5 c1549160qJ5 = (C1549160qJ5) kitModel;
        Integer value = c1549160qJ5.LJJJJLI.getValue();
        if (value == null || value.intValue() != 2 || !TextUtils.equals(c1549160qJ5.LJJLL.getValue(), "user_profile")) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuickShopBusiness(IBulletBusiness bulletBusiness) {
        super(bulletBusiness);
        Intrinsics.checkNotNullParameter(bulletBusiness, "bulletBusiness");
    }

    public final void LJIIJ(String str) {
        String str2;
        if (!this.LIZLLL && LJIIIZ()) {
            this.LIZLLL = true;
            if (this.LIZJ) {
                if (this.LIZIZ) {
                    str2 = "failed_app";
                } else {
                    str2 = "success";
                }
            } else {
                str2 = "failed_user";
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("author_id", str);
            eventMapBuilderNewBuilder.appendParam("enter_method", "click");
            eventMapBuilderNewBuilder.appendParam("is_success", str2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_flash_store", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.bullet.business.QuickShopBusiness", "com.ss.android.ugc.aweme.bullet.business.QuickShopBusiness", "logEnterStatus", "(Ljava/lang/String;)V", "0");
        }
    }
}
