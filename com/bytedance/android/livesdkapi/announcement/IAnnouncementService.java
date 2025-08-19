package com.bytedance.android.livesdkapi.announcement;

import X.AnonymousClass1896;
import X.C0B46;
import X.C1487890oiG;
import X.C182W;
import X.C212773188i;
import X.C212778188n;
import X.C212780188p;
import X.InterfaceC1487870oiE;
import X.InterfaceC1488050oiW;
import X.InterfaceC1488180oij;
import X.InterfaceC1488370oj2;
import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdk.announce.AnnouncementInfo;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

@ServiceLookup("com.bytedance.android.livesdk.announcement.AnnouncementServiceImpl")
/* loaded from: classes25.dex */
public interface IAnnouncementService extends IMiddlewareAnnouncementService {
    public static final C1487890oiG Companion = C1487890oiG.LIZ;

    @Override // com.bytedance.android.livesdkapi.announcement.IMiddlewareAnnouncementService
    /* synthetic */ boolean addAudienceAnnounceCalendar(Context context, long j, String str, String str2, int i, Map<String, String> map, List<Integer> list);

    /* synthetic */ boolean addAudienceAnnounceCalendar(Context context, String str, String str2, String str3, String str4, int i, Map<String, String> map, List<Integer> list);

    boolean announcementIsOpen(Context context);

    void changeAnnounceStickSwitchStatus(boolean z);

    RecyclerView.ViewHolder createAnchorAnnouncementDynamicViewHolder(Context context, boolean z, String str, Function0<Unit> function0);

    Object createAnnouncementEntryWidget(Context context, boolean z, String str, InterfaceC1488180oij interfaceC1488180oij, String str2, boolean z2, boolean z3);

    RecyclerView.ViewHolder createAudienceAnnouncementDynamicViewHolder(Context context, String str, boolean z, String str2, String str3);

    boolean currentAnnouncementStickerSwitchStatus();

    boolean enable();

    boolean enableAnnounceGroupOpt();

    void fetchAnnouncement();

    AnnouncementInfo getAnnouncementInfo(Context context, AnnouncementInfo announcementInfo);

    Observable<Boolean> getAnnouncementObserver();

    boolean getNeedShowFanGroupEntry();

    void openAnnouncementChooseDialogOpt(OpenAnnounceChooseConfig openAnnounceChooseConfig);

    void openAnnouncementCreateDialogOpt(OpenAnnounceSettingConfig openAnnounceSettingConfig);

    void openAnnouncementCreateSuccessDialog(AnonymousClass1896 anonymousClass1896);

    void openAnnouncementDateChooseDialog(C212778188n c212778188n);

    void openAnnouncementInstructionDialog(Context context, boolean z);

    void openAnnouncementMoreSettingDialog(C212780188p c212780188p);

    void openAnnouncementRepeatWeekChooseDialog(C212773188i c212773188i);

    void openAnnouncementSequenceTipDialog(C0B46 c0b46);

    void openAnnouncementSettingDialog(Context context, boolean z, boolean z2, String str, String str2, boolean z3, InterfaceC1488050oiW interfaceC1488050oiW);

    void openAnnouncementSettingDialogPreview(Context context, boolean z, String str, String str2, String str3, boolean z2, boolean z3, boolean z4, boolean z5, Map<String, String> map, InterfaceC1488050oiW interfaceC1488050oiW);

    @Deprecated(message = "交互调整后请直接打开SettingDialog")
    void openAnnouncementSettingEntryDialog(Context context, boolean z, String str, InterfaceC1488370oj2 interfaceC1488370oj2);

    @Deprecated(message = "交互调整后请直接打开SettingDialog")
    void openAnnouncementTimeSettingDialog(Context context, boolean z, String str, Function1<? super C182W, Unit> function1);

    void openAnnouncementUpdateDialogOpt(OpenAnnounceSettingConfig openAnnounceSettingConfig);

    void operateAnnouncementFromStickPanel(Context context, InterfaceC1487870oiE interfaceC1487870oiE);

    @Override // com.bytedance.android.livesdkapi.announcement.IMiddlewareAnnouncementService
    /* synthetic */ Disposable queryAnnouncementStatus(long j, boolean z, Function1<? super Boolean, Unit> function1, Function1<? super Throwable, Unit> function12);

    @Override // com.bytedance.android.livesdkapi.announcement.IMiddlewareAnnouncementService
    /* synthetic */ void removeAudienceAnnounceCalendar(Context context, String str);

    void setAnnouncementInfo(Context context, AnnouncementInfo announcementInfo);

    @Override // com.bytedance.android.livesdkapi.announcement.IMiddlewareAnnouncementService
    /* synthetic */ Disposable subscribeAnnouncementOpt(long j, String str, String str2, boolean z, String str3, Function0<Unit> function0);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CloseAction {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CloseAction[] $VALUES;
        public static final CloseAction ANNOUNCE_CHANGED;
        public static final CloseAction BIND_VIDEO_SUCCESS;
        public static final CloseAction CANNOT_FIND_ANNOUNCEMENT;
        public static final CloseAction CHANGE_SUCCESS;
        public static final CloseAction CHOSEN_ANNOUNCEMENT_CHANGED;
        public static final CloseAction CREATE_SUCCESS;
        public static final CloseAction DELETE_SUCCESS;
        public static final CloseAction ONLY_DISMISS;
        public static final CloseAction UPDATE_SUCCESS;

        /* renamed from: default, reason: not valid java name */
        public static final CloseAction f3default;
        public AnnouncementInfo announcementInfo;

        public CloseAction() {
            throw null;
        }

        public static EnumEntries<CloseAction> getEntries() {
            return $ENTRIES;
        }

        public final AnnouncementInfo getAnnouncementInfo() {
            return this.announcementInfo;
        }

        public static CloseAction[] values() {
            return (CloseAction[]) $VALUES.clone();
        }

        static {
            CloseAction closeAction = new CloseAction("ANNOUNCE_CHANGED", 0, null, 1, null);
            ANNOUNCE_CHANGED = closeAction;
            CloseAction closeAction2 = new CloseAction("CANNOT_FIND_ANNOUNCEMENT", 1, null, 1, null);
            CANNOT_FIND_ANNOUNCEMENT = closeAction2;
            CloseAction closeAction3 = new CloseAction("BIND_VIDEO_SUCCESS", 2, null, 1, null);
            BIND_VIDEO_SUCCESS = closeAction3;
            CloseAction closeAction4 = new CloseAction("ONLY_DISMISS", 3, null, 1, null);
            ONLY_DISMISS = closeAction4;
            CloseAction closeAction5 = new CloseAction("DELETE_SUCCESS", 4, null, 1, null);
            DELETE_SUCCESS = closeAction5;
            CloseAction closeAction6 = new CloseAction("CREATE_SUCCESS", 5, null, 1, null);
            CREATE_SUCCESS = closeAction6;
            CloseAction closeAction7 = new CloseAction("UPDATE_SUCCESS", 6, null, 1, null);
            UPDATE_SUCCESS = closeAction7;
            CloseAction closeAction8 = new CloseAction("CHANGE_SUCCESS", 7, null, 1, null);
            CHANGE_SUCCESS = closeAction8;
            CloseAction closeAction9 = new CloseAction("CHOSEN_ANNOUNCEMENT_CHANGED", 8, null, 1, null);
            CHOSEN_ANNOUNCEMENT_CHANGED = closeAction9;
            CloseAction closeAction10 = new CloseAction("default", 9, null, 1, null);
            f3default = closeAction10;
            CloseAction[] closeActionArr = {closeAction, closeAction2, closeAction3, closeAction4, closeAction5, closeAction6, closeAction7, closeAction8, closeAction9, closeAction10};
            $VALUES = closeActionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(closeActionArr);
        }

        public final void setAnnouncementInfo(AnnouncementInfo announcementInfo) {
            this.announcementInfo = announcementInfo;
        }

        public static CloseAction valueOf(String str) {
            return (CloseAction) Enum.valueOf(CloseAction.class, str);
        }

        public CloseAction(String str, int i, AnnouncementInfo announcementInfo, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this.announcementInfo = (i2 & 1) != 0 ? null : announcementInfo;
        }
    }
}
