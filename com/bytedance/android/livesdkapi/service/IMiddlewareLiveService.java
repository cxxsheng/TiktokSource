package com.bytedance.android.livesdkapi.service;

import X.AnonymousClass0681;
import X.C0B36;
import X.InterfaceC1407340mcL;
import X.InterfaceC283580AxF;
import X.InterfaceC311710C3q;
import X.InterfaceC904320ZSx;
import X.InterfaceC921640Zyx;
import X.InterfaceC944200aZL;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdk.chatroom.multitask.ILiveInnerDependentTaskHelper;
import com.bytedance.android.livesdkapi.calendar.ICalendarManager;
import com.bytedance.android.livesdkapi.livetrace.ILiveCloudGameTraceMonitor;
import com.bytedance.android.livesdkapi.livetrace.ILiveGameTraceMonitor;
import com.bytedance.android.livesdkapi.model.ParseSeiData;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService;
import com.bytedance.android.livesdkapi.util.IInteractPlayView;
import kotlin.Pair;

/* loaded from: classes16.dex */
public interface IMiddlewareLiveService extends IService {
    void addRecordStatsChangeListener(AnonymousClass0681 anonymousClass0681);

    ICalendarManager getCalendarManager(Context context);

    ILiveCloudGameTraceMonitor getCloudGameTraceMonitor();

    InterfaceC921640Zyx getCommonMonitorService();

    ICurrentInteractionUiAction getCurrentInteractionUiAction();

    ILiveGameTraceMonitor getGameTraceMonitor();

    IInteractPlayView getInteractPlayView(Context context);

    InterfaceC311710C3q getKtvComponentFeedViewManage();

    ILiveInnerDependentTaskHelper getLiveInnerDependentTaskHelper();

    InterfaceC283580AxF getLiveInnerIndependentManage();

    C0B36 getLiveOntologyRecord();

    InterfaceC904320ZSx getLivePreviewMultiLinkCommonWidget();

    <T> T getLiveSettingValue(String str, T t2);

    long getNotificationOppositeValue(long j);

    Pair<Integer, Integer> getSeiVersionAndUILayoutForMultiLink(int i, int i2);

    boolean handleSchema(Context context, Uri uri);

    boolean isRecording();

    boolean isSupportedCommonInteractFeedView(int i, int i2);

    ILivePlayerService livePlayerService();

    void notificationSettingModify(Context context, String str, long j, String str2, InterfaceC944200aZL interfaceC944200aZL, boolean z);

    ParseSeiData parseSeiDataBySei(String str);

    void postDialogSuccess(boolean z);

    void registerUgDialog(InterfaceC1407340mcL interfaceC1407340mcL);

    void removeRecordStatsChangeListener(AnonymousClass0681 anonymousClass0681);

    boolean shouldUseNewLivePlayerLayout();

    boolean shouldUsePkFeedViewFix();

    void showLivePrivilegeManagerDialog(Context context);

    void showLiveProfileManagerDialog(Context context);

    void unRegisterUgDialog(InterfaceC1407340mcL interfaceC1407340mcL);
}
