package com.ss.android.ugc.aweme.lancet.refact;

import X.C0WOW;
import X.C840840Wrv;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.lancet.refact.CustomViewPagerInvoker;
import dmt.viewpager.DmtViewPager;
import dmt.viewpager.ICustomViewPagerInvoker;

/* loaded from: classes46.dex */
public class CustomViewPagerInvoker implements ICustomViewPagerInvoker {
    public static volatile CustomViewPagerInvoker singletonServiceImplInstanceOfSPI;

    public static CustomViewPagerInvoker createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (CustomViewPagerInvoker.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new CustomViewPagerInvoker();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // dmt.viewpager.ICustomViewPagerInvoker
    public void invoke(Object obj) {
        injectListener(obj);
    }

    public static ICustomViewPagerInvoker createICustomViewPagerInvokerbyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICustomViewPagerInvoker.class, z);
        if (serviceFromMap != null) {
            return (ICustomViewPagerInvoker) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    public static void injectListener(final Object obj) {
        C0WOW.LIZ(new Runnable() { // from class: X.1EWs
            @Override // java.lang.Runnable
            public final void run() {
                CustomViewPagerInvoker.lambda$injectListener$0(obj);
            }
        });
    }

    public static /* synthetic */ void lambda$injectListener$0(Object obj) {
        if (obj instanceof DmtViewPager) {
            ((DmtViewPager) obj).LIZJ(new C840840Wrv());
        }
    }
}
