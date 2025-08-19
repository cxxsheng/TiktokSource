package com.ss.android.ugc.aweme.lancet.refact;

import X.C02EY;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.viewpager.widget.ViewPager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import dmt.viewpager.DmtViewPager;
import dmt.viewpager.IJatoBoostInvoker;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes46.dex */
public class JatoBoostInvoker implements IJatoBoostInvoker {
    public static volatile JatoBoostInvoker singletonServiceImplInstanceOfSPI;
    public static ViewPager.SimpleOnPageChangeListener pagerJatoListener = new ViewPager.SimpleOnPageChangeListener() { // from class: com.ss.android.ugc.aweme.lancet.refact.JatoBoostInvoker.1
        @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i) {
            if (i == 1) {
                PlayerJatoHelper.onViewPagerScroll();
            }
        }
    };
    public static ConcurrentHashMap<String, Long> lastJatoTime = new ConcurrentHashMap<>();

    public static JatoBoostInvoker createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (JatoBoostInvoker.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new JatoBoostInvoker();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    public static IJatoBoostInvoker createIJatoBoostInvokerbyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IJatoBoostInvoker.class, z);
        if (serviceFromMap != null) {
            return (IJatoBoostInvoker) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // dmt.viewpager.IJatoBoostInvoker
    public void invoke(DmtViewPager dmtViewPager) {
        if (dmtViewPager != null) {
            dmtViewPager.LJJIJLIJ(pagerJatoListener);
            dmtViewPager.LIZJ(pagerJatoListener);
        }
        if (isEnable("setDmtViewPagerAdapter")) {
            PlayerJatoHelper.onViewPagerSetAdapter("setAdapter");
        }
    }

    public static boolean isEnable(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (lastJatoTime.containsKey(str)) {
            if (SystemClock.elapsedRealtime() - lastJatoTime.get(str).longValue() <= C02EY.LIZ.getValue().longValue()) {
                return false;
            }
            lastJatoTime.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
            return true;
        }
        lastJatoTime.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
        return true;
    }
}
