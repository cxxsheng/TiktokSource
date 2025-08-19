package com.ss.android.ugc.aweme.lego.processor;

import com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.ShowTeenDialogInflate;
import com.ss.android.ugc.aweme.homepage.ui.inflate.X2CActivityMain;
import com.ss.android.ugc.aweme.homepage.ui.inflate.X2CFragmentMain;
import com.ss.android.ugc.aweme.homepage.ui.inflate.X2CFragmentMainPage;
import com.ss.android.ugc.aweme.lego.LegoInflate;
import com.ss.android.ugc.aweme.lego.inflate.SwipUpGuideInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.MainBottomInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.PreDrawableInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CFragmentFeed;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes21.dex */
public class InflateProvider {
    public static volatile Map<String, Class<? extends LegoInflate>> cache;

    public static LegoInflate get(String str) {
        if (cache == null) {
            synchronized (InflateProvider.class) {
                if (cache == null) {
                    cache = new HashMap();
                    cache.put("X2CFragmentFeed", X2CFragmentFeed.class);
                    cache.put("ShowTeenDialogInflate", ShowTeenDialogInflate.class);
                    cache.put("MainBottomInflate", MainBottomInflate.class);
                    cache.put("X2CFragmentMain", X2CFragmentMain.class);
                    cache.put("PreDrawableInflate", PreDrawableInflate.class);
                    cache.put("X2CActivityMain", X2CActivityMain.class);
                    cache.put("X2CItemFeed", X2CItemFeed.class);
                    cache.put("SwipUpGuideInflate", SwipUpGuideInflate.class);
                    cache.put("X2CFragmentMainPage", X2CFragmentMainPage.class);
                }
            }
        }
        Class<? extends LegoInflate> cls = cache.get(str);
        if (cls == null) {
            return null;
        }
        try {
            return cls.newInstance();
        } catch (Exception unused) {
            return null;
        }
    }
}
