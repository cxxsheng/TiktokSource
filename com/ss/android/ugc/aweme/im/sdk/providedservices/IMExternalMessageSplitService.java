package com.ss.android.ugc.aweme.im.sdk.providedservices;

import X.C1723450uqC;
import X.C1736950vBy;
import X.C1853290yDc;
import X.C1853300yDd;
import X.C1853310yDe;
import X.C1853330yDg;
import X.C579310Mh4;
import X.C778250UYa;
import X.InterfaceC1339640kr9;
import X.InterfaceC1853410yDo;
import X.InterfaceC1866060yYD;
import X.InterfaceC556730Llk;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.ConversationCellSmartPredictHelper;
import com.ss.android.ugc.aweme.im.compatible.MessageListPerfMonitor;
import com.ss.android.ugc.aweme.im.sdk.messagepageactivity.MessagePageActivity;
import com.ss.android.ugc.aweme.im.sdk.relations.split.FamiliarTopAdapter;
import com.ss.android.ugc.aweme.im.service.IIMMessageSplitService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class IMExternalMessageSplitService implements IIMMessageSplitService {
    public static volatile IMExternalMessageSplitService singletonServiceImplInstanceOfSPI;

    public static IMExternalMessageSplitService createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (IMExternalMessageSplitService.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new IMExternalMessageSplitService();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMessageSplitService
    public void refreshFriendTabTopData() {
        C1853290yDc c1853290yDc = C1853290yDc.LIZ;
        C1853290yDc.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IInternalMessageSplitService
    public boolean isImPageSplitToFamiliar() {
        return InternalMessageSplitService.createIInternalMessageSplitServicebyMonsterPlugin(false).isImPageSplitToFamiliar();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMessageSplitService
    public int getIMUnreadCount() {
        int iLJIJI = (int) C1723450uqC.LIZ().LJIJI(null);
        IMModuleTag iMModuleTag = IMModuleTag.MESSAGE_SPLIT;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("message unread count = ");
        sb.append(iLJIJI);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        return iLJIJI;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMessageSplitService
    public void clearWhiteListCell() {
        C1853290yDc c1853290yDc = C1853290yDc.LIZ;
        for (Map.Entry<String, C1853330yDg> entry : C1853290yDc.LIZJ.entrySet()) {
            if (entry.getValue().LJI <= 0) {
                C1853290yDc.LIZJ.remove(entry.getKey());
            }
        }
        C778250UYa.LIZ.clear();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMessageSplitService
    public boolean hasUnreadSessionData() {
        C1853290yDc c1853290yDc = C1853290yDc.LIZ;
        Iterator<Map.Entry<String, C1853330yDg>> it = C1853290yDc.LIZJ.entrySet().iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (it.next().getValue().LJI > 0) {
                z = true;
            }
        }
        return z;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMessageSplitService
    public boolean hasFamiliarTopData() {
        C1853290yDc c1853290yDc = C1853290yDc.LIZ;
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        C1853310yDe.LIZIZ(arrayList, C1853290yDc.LIZJ, false);
        if (!arrayList.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("msg_split isFinalListNotEmpty, unreadSessionMap = ");
            sb.append(arrayList.size());
            IMLog.i(StringBuilderCache.release(sb));
        } else {
            C1853310yDe.LIZIZ(arrayList, C1853290yDc.LIZLLL, true);
            if (!arrayList.isEmpty()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("msg_split isFinalListNotEmpty, recentlySessionMap = ");
                sb2.append(arrayList.size());
                IMLog.i(StringBuilderCache.release(sb2));
            } else {
                C1853310yDe.LIZ(C1853290yDc.LJ, arrayList);
                if (!arrayList.isEmpty()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("msg_split isFinalListNotEmpty, onlineSessionList = ");
                    sb3.append(arrayList.size());
                    IMLog.i(StringBuilderCache.release(sb3));
                } else {
                    C1853310yDe.LIZ(C1853290yDc.LIZIZ(false), arrayList);
                    if (!arrayList.isEmpty()) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("msg_split isFinalListNotEmpty, userSessionList = ");
                        sb4.append(arrayList.size());
                        IMLog.i(StringBuilderCache.release(sb4));
                    }
                    IMModuleTag iMModuleTag = IMModuleTag.MESSAGE_SPLIT;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("hasFamiliarTopData = ");
                    sb5.append(z);
                    IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb5), null);
                    return z;
                }
            }
        }
        z = true;
        IMModuleTag iMModuleTag2 = IMModuleTag.MESSAGE_SPLIT;
        StringBuilder sb52 = StringBuilderCache.get();
        sb52.append("hasFamiliarTopData = ");
        sb52.append(z);
        IMLog2.LIZ(iMModuleTag2, StringBuilderCache.release(sb52), null);
        return z;
    }

    public static IIMMessageSplitService createIIMMessageSplitServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IIMMessageSplitService.class, z);
        if (serviceFromMap != null) {
            return (IIMMessageSplitService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMessageSplitService
    public BaseAdapter<Object> createFriendTabTopAdapter(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new FamiliarTopAdapter(context);
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMessageSplitService
    public boolean isFromMessageInFamiliar(Activity activity) {
        C579310Mh4.LIZJ().getClass();
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMessageSplitService
    public boolean isInFragment5(Activity activity) {
        C579310Mh4.LIZJ().getClass();
        return C1736950vBy.LJIIIZ(activity);
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMessageSplitService
    public void removeDataChangedListener(InterfaceC556730Llk listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1853290yDc c1853290yDc = C1853290yDc.LIZ;
        C1853290yDc.LJI.remove(listener);
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMessageSplitService
    public void setDataChangedListener(InterfaceC556730Llk listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1853290yDc c1853290yDc = C1853290yDc.LIZ;
        C1853290yDc.LJI.add(listener);
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMessageSplitService
    public void clickMsgTabFromOutside(Activity activity) {
        if (activity instanceof FragmentActivity) {
            FragmentManager supportFragmentManager = ((FragmentActivity) activity).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            List<Fragment> fragments = supportFragmentManager.getFragments();
            Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
            if (fragments.size() > 0) {
                Fragment fragment = fragments.get(0);
                if (fragment.getChildFragmentManager().getFragments().size() > 0) {
                    ActivityResultCaller activityResultCaller = (Fragment) fragment.getChildFragmentManager().getFragments().get(0);
                    if ((activityResultCaller instanceof InterfaceC1853410yDo) && (activityResultCaller instanceof InterfaceC1339640kr9)) {
                        ActivityResultCaller fragmentByName = ((InterfaceC1853410yDo) activityResultCaller).getFragmentByName("NOTIFICATION");
                        if (fragmentByName != null && (fragmentByName instanceof InterfaceC1866060yYD)) {
                            ((InterfaceC1866060yYD) fragmentByName).pn();
                        } else {
                            IMLog.LIZJ("message fragment is null not found");
                        }
                    }
                }
            }
        }
        ConversationCellSmartPredictHelper.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMessageSplitService
    public void subscribe(FragmentActivity fragmentActivity) {
        int iIntValue;
        C1853290yDc c1853290yDc = C1853290yDc.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("msg_split subscribe, activity = ");
        sb.append(fragmentActivity);
        IMLog.i(StringBuilderCache.release(sb));
        if (fragmentActivity != null) {
            C1853300yDd c1853300yDd = new C1853300yDd(fragmentActivity, C1853290yDc.LIZJ, C1853290yDc.LIZLLL);
            C1853290yDc.LJII = c1853300yDd;
            c1853300yDd.LIZLLL.Zk1().observe(c1853300yDd.LIZ, c1853300yDd.LJ);
            NextLiveData<Integer> nextLiveDataZk1 = c1853300yDd.LIZLLL.Zk1();
            Integer value = c1853300yDd.LIZLLL.Zk1().getValue();
            if (value != null) {
                iIntValue = value.intValue();
            } else {
                iIntValue = 0;
            }
            nextLiveDataZk1.postValue(Integer.valueOf(iIntValue + 1));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMessageSplitService
    public void enterMessagesPageFromFamiliar(Context context, long j) {
        MessageListPerfMonitor messageListPerfMonitor = MessageListPerfMonitor.LIZ;
        MessageListPerfMonitor.LJIIJ(j);
        Intrinsics.checkNotNull(context);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, new Intent(context, (Class<?>) MessagePageActivity.class));
    }
}
