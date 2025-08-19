package defpackage;

import X.C712880Rr1;
import X.C712910Rr4;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.filter.FilterParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.filter.FilterParamsNewType;

/* loaded from: classes10.dex */
public final class b2 {
    public static final C712910Rr4 LIZIZ(FilterBean filterBean, float f) {
        String str = null;
        if (filterBean == null) {
            return null;
        }
        C712910Rr4 c712910Rr4 = new C712910Rr4(FilterParamsNewType.ADJUSTMENT, 2046);
        c712910Rr4.LJ = filterBean.getFilterFolder();
        String resId = filterBean.getResId();
        if (resId != null) {
            str = resId;
        }
        c712910Rr4.LJI = str;
        c712910Rr4.LJIIIZ = f;
        c712910Rr4.LJFF = String.valueOf(filterBean.getId());
        c712910Rr4.LJIIJ = filterBean.getName();
        return c712910Rr4;
    }

    public static final FilterParams LIZ(FilterBean filterBean, boolean z, float f) {
        if (filterBean == null) {
            return null;
        }
        FilterParams filterParams = new FilterParams(FilterParams.Type.ADJUSTMENT);
        filterParams.LIZLLL = true;
        String name = filterBean.getName();
        name.toString();
        filterParams.LIZIZ = new C712880Rr1(name, String.valueOf(filterBean.getId()), z, filterBean.getFilterFolder(), f, 16);
        return filterParams;
    }
}
