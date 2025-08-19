package com.ss.android.ugc.aweme.services.clonex;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.effectmanager.EffectManager;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes5.dex */
public interface ICloneXService {
    void clearUserConfigCache(Context context, String str);

    void destroyCloneX();

    EffectManager getEffectManager(Context context);

    void notifyAndClear(ResultData resultData);

    void setEditVideoListener(Function1<? super NaviPublishMediaInfo, Unit> function1);

    void setExperiment(int i, Object obj);

    void setFriendsFetcher(IFriendsFetcher iFriendsFetcher);

    void setGeckoLoader(IGeckoLoader iGeckoLoader);

    void setLightInteractionMsgListener(Function2<? super String, ? super String, Unit> function2);

    void setLogger(Function2<? super LogLevel, ? super String, Unit> function2);

    void setMusicFetcher(IMusicFetcher iMusicFetcher);

    void setPrivateChatPageListener(Function1<? super String, Unit> function1);

    void setProfileApi(IProfile iProfile);

    void setPublishListener(Function1<? super NaviPublishMediaInfo, Unit> function1);

    void setShareApi(IShare iShare);

    void showChangeRoleBottomSheet(FragmentActivity fragmentActivity, FontEndInfo fontEndInfo, Function1<? super ArrayList<ChosenUser>, Unit> function1);

    void start(Context context, ProfileNaviParam profileNaviParam, Function1<? super ResultData, Unit> function1);

    void startService(Context context);

    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void start$default(ICloneXService iCloneXService, Context context, ProfileNaviParam profileNaviParam, Function1 function1, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    function1 = null;
                }
                iCloneXService.start(context, profileNaviParam, function1);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: start");
        }
    }
}
