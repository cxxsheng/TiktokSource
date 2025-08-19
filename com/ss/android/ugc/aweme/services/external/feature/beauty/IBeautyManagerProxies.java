package com.ss.android.ugc.aweme.services.external.feature.beauty;

import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.services.external.feature.beauty.IBeautyPanelProxies;
import java.util.List;

/* loaded from: classes47.dex */
public interface IBeautyManagerProxies {

    public interface DataManager {

        public static final class DefaultImpls {
        }

        IBeautyPanelProxies.BeautyCategoryGender getCurGender();

        LiveData<List<IBeautyPanelProxies.BeautyComposerInfo>> getDownloadedNodes();

        LiveData<List<IBeautyPanelProxies.BeautyComposerInfo>> getInitComposerNodes();

        void initComposerData(String str, RequestListener requestListener);

        void initComposerEffect(boolean z, IBeautyPanelProxies.BeautyCategoryGender beautyCategoryGender);

        void release();

        void setCurGender(IBeautyPanelProxies.BeautyCategoryGender beautyCategoryGender);
    }

    public interface DataSyncManager {
        void saveLastGender(String str);
    }

    public interface PersistenceManager {

        public static final class DefaultImpls {
        }

        float getBeautyTagValue(IBeautyPanelProxies.ComposerBeauty composerBeauty, IBeautyPanelProxies.BeautyCategoryGender beautyCategoryGender, String str, float f);

        int getDetectFemaleCount();

        List<IBeautyPanelProxies.BeautyCategory> getPanelDataFromLocal();

        String getSelectedAlbumResId(IBeautyPanelProxies.BeautyCategoryGender beautyCategoryGender, IBeautyPanelProxies.ComposerBeauty composerBeauty);

        String getSelectedBeauty(IBeautyPanelProxies.BeautyCategoryGender beautyCategoryGender, String str);

        String getSelectedCategory(IBeautyPanelProxies.BeautyCategoryGender beautyCategoryGender);

        void saveBeautyTagValue(IBeautyPanelProxies.ComposerBeauty composerBeauty, IBeautyPanelProxies.BeautyCategoryGender beautyCategoryGender, String str, float f);

        void saveDetectFemaleCount(int i);

        void savePanelData2Local(List<? extends IBeautyPanelProxies.BeautyCategory> list);

        void saveSelectedAlbumResId(IBeautyPanelProxies.ComposerBeauty composerBeauty, IBeautyPanelProxies.BeautyCategoryGender beautyCategoryGender);

        void saveSelectedBeauty(IBeautyPanelProxies.ComposerBeauty composerBeauty, IBeautyPanelProxies.BeautyCategoryGender beautyCategoryGender);

        void saveSelectedCategory(IBeautyPanelProxies.BeautyCategoryGender beautyCategoryGender, String str);
    }

    public interface RequestListener {
        void onFail(Exception exc);

        void onSuccess(List<? extends IBeautyPanelProxies.BeautyCategory> list);
    }
}
