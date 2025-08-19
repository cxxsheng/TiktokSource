package com.bytedance.android.xrsdk.api.host;

import X.C1I5J;
import X.C1ISH;
import X.C1ISI;
import X.C2301071EvO;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes49.dex */
public interface IXrtcHostFeedShareComponent {

    /* loaded from: classes31.dex */
    public interface XrTogetherFeedActivityCallback {
        void onConsumed();
    }

    public interface XrVoiceTraitListener {
        void audioClose();

        void audioFlush();

        int audioOpen(C2301071EvO c2301071EvO);

        void audioPause();

        void audioResume();

        Integer audioStart(C2301071EvO c2301071EvO);

        int audioWrite(C1I5J c1i5j);

        int getLatency();
    }

    boolean LIZIZ();

    XrVoiceTraitListener LIZJ();

    void LIZLLL();

    boolean LJ();

    void LJIIJJI(Long l, String str, Boolean bool);

    void LJIIL(String str, Integer num, Boolean bool, HashMap<String, String> map);

    ArrayList<Integer> LJIILIIL();

    long LJIILJJIL();

    List<String> LJIILL();

    void LJIILLIIL(int i, int i2);

    void LJIIZILJ();

    void LJIJ();

    boolean LJIJI();

    boolean LJIJJ();

    void LJIJJLI(Fragment fragment);

    boolean LJIL();

    void LJJ(boolean z, int i, Observer<Long> observer);

    String LJJI();

    boolean LJJIFFI();

    String LJJII();

    long LJJIII();

    boolean LJJIIJ();

    void LJJIIJZLJL();

    void LJJIIZ(XrTogetherFeedActivityInfo xrTogetherFeedActivityInfo, C1ISH c1ish);

    void LJJIIZI(String str, String str2, C1ISI c1isi);

    void LJJIJ();

    View getMicrophoneViewExternal();

    String getRoomId();

    void onEnterCleanModeEvent(boolean z);

    void onRequestLandscape();

    void updatePinchMode(boolean z);

    void updateTextureViewVisible(boolean z);

    /* loaded from: classes31.dex */
    public static final class XrTogetherFeedActivityInfo {
        public final String aweme_id;
        public final String tag;
        public final String text;

        public final String getAweme_id() {
            return this.aweme_id;
        }

        public final String getTag() {
            return this.tag;
        }

        public final String getText() {
            return this.text;
        }

        public XrTogetherFeedActivityInfo(String str, String str2, String str3) {
            this.aweme_id = str;
            this.text = str2;
            this.tag = str3;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes31.dex */
    public static final class ShareFeedStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ShareFeedStatus[] $VALUES;
        public static final ShareFeedStatus GAME;
        public static final ShareFeedStatus SHARING_CHALLENGE_LIST;
        public static final ShareFeedStatus SHARING_FAVORITE;
        public static final ShareFeedStatus SHARING_MEDIA_LIST;
        public static final ShareFeedStatus SHARING_PUBLISH;
        public static final ShareFeedStatus SHARING_RECOMMEND;
        public static final ShareFeedStatus WATCHING;

        public static EnumEntries<ShareFeedStatus> getEntries() {
            return $ENTRIES;
        }

        public static ShareFeedStatus[] values() {
            return (ShareFeedStatus[]) $VALUES.clone();
        }

        static {
            ShareFeedStatus shareFeedStatus = new ShareFeedStatus("WATCHING", 0);
            WATCHING = shareFeedStatus;
            ShareFeedStatus shareFeedStatus2 = new ShareFeedStatus("SHARING_RECOMMEND", 1);
            SHARING_RECOMMEND = shareFeedStatus2;
            ShareFeedStatus shareFeedStatus3 = new ShareFeedStatus("SHARING_PUBLISH", 2);
            SHARING_PUBLISH = shareFeedStatus3;
            ShareFeedStatus shareFeedStatus4 = new ShareFeedStatus("SHARING_FAVORITE", 3);
            SHARING_FAVORITE = shareFeedStatus4;
            ShareFeedStatus shareFeedStatus5 = new ShareFeedStatus("SHARING_CHALLENGE_LIST", 4);
            SHARING_CHALLENGE_LIST = shareFeedStatus5;
            ShareFeedStatus shareFeedStatus6 = new ShareFeedStatus("SHARING_MEDIA_LIST", 5);
            SHARING_MEDIA_LIST = shareFeedStatus6;
            ShareFeedStatus shareFeedStatus7 = new ShareFeedStatus("GAME", 6);
            GAME = shareFeedStatus7;
            ShareFeedStatus[] shareFeedStatusArr = {shareFeedStatus, shareFeedStatus2, shareFeedStatus3, shareFeedStatus4, shareFeedStatus5, shareFeedStatus6, shareFeedStatus7};
            $VALUES = shareFeedStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(shareFeedStatusArr);
        }

        public static ShareFeedStatus valueOf(String str) {
            return (ShareFeedStatus) Enum.valueOf(ShareFeedStatus.class, str);
        }

        public ShareFeedStatus(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes31.dex */
    public static final class TargetUserType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TargetUserType[] $VALUES;
        public static final TargetUserType Anchor;
        public static final TargetUserType Audience;
        public static final TargetUserType Author;

        public static EnumEntries<TargetUserType> getEntries() {
            return $ENTRIES;
        }

        public static TargetUserType[] values() {
            return (TargetUserType[]) $VALUES.clone();
        }

        static {
            TargetUserType targetUserType = new TargetUserType("Anchor", 0);
            Anchor = targetUserType;
            TargetUserType targetUserType2 = new TargetUserType("Audience", 1);
            Audience = targetUserType2;
            TargetUserType targetUserType3 = new TargetUserType("Author", 2);
            Author = targetUserType3;
            TargetUserType[] targetUserTypeArr = {targetUserType, targetUserType2, targetUserType3};
            $VALUES = targetUserTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(targetUserTypeArr);
        }

        public static TargetUserType valueOf(String str) {
            return (TargetUserType) Enum.valueOf(TargetUserType.class, str);
        }

        public TargetUserType(String str, int i) {
        }
    }
}
