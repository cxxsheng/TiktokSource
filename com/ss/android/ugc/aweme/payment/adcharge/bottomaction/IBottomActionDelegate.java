package com.ss.android.ugc.aweme.payment.adcharge.bottomaction;

import X.C1691830u1C;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes28.dex */
public interface IBottomActionDelegate {
    public static final C1691830u1C LIZ = C1691830u1C.LIZ;

    void LIZ();

    void LJIILIIL();

    void LJIILJJIL(FeedPausePlayParam feedPausePlayParam);

    void LJIILL(QContext qContext, VideoItemParams videoItemParams, Aweme aweme);

    void LJIILLIIL();

    void LJIIZILJ(DuxTextView duxTextView);

    void LJIJ(DuxTextView duxTextView);

    void LJIJI(DuxTextView duxTextView, DuxTextView duxTextView2);

    void LJIJJ(FeedPlayProgressParam feedPlayProgressParam, String str);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class IBottomActionDelegateType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ IBottomActionDelegateType[] $VALUES;
        public static final IBottomActionDelegateType AUTO_UNLOCK_NEXT;
        public static final IBottomActionDelegateType IAA;
        public static final IBottomActionDelegateType IAA_WITH_STANDBY_MODE;
        public static final IBottomActionDelegateType LVIDEO;
        public static final IBottomActionDelegateType LVIDEO_VIP;
        public static final IBottomActionDelegateType NONE;
        public static final IBottomActionDelegateType PLAY_AHEAD;
        public static final IBottomActionDelegateType SERIES_VIP;
        public static final IBottomActionDelegateType SERIES_VIP_WITH_IAA;

        public static EnumEntries<IBottomActionDelegateType> getEntries() {
            return $ENTRIES;
        }

        public static IBottomActionDelegateType[] values() {
            return (IBottomActionDelegateType[]) $VALUES.clone();
        }

        static {
            IBottomActionDelegateType iBottomActionDelegateType = new IBottomActionDelegateType("NONE", 0);
            NONE = iBottomActionDelegateType;
            IBottomActionDelegateType iBottomActionDelegateType2 = new IBottomActionDelegateType("LVIDEO", 1);
            LVIDEO = iBottomActionDelegateType2;
            IBottomActionDelegateType iBottomActionDelegateType3 = new IBottomActionDelegateType("PLAY_AHEAD", 2);
            PLAY_AHEAD = iBottomActionDelegateType3;
            IBottomActionDelegateType iBottomActionDelegateType4 = new IBottomActionDelegateType("IAA", 3);
            IAA = iBottomActionDelegateType4;
            IBottomActionDelegateType iBottomActionDelegateType5 = new IBottomActionDelegateType("SERIES_VIP", 4);
            SERIES_VIP = iBottomActionDelegateType5;
            IBottomActionDelegateType iBottomActionDelegateType6 = new IBottomActionDelegateType("SERIES_VIP_WITH_IAA", 5);
            SERIES_VIP_WITH_IAA = iBottomActionDelegateType6;
            IBottomActionDelegateType iBottomActionDelegateType7 = new IBottomActionDelegateType("AUTO_UNLOCK_NEXT", 6);
            AUTO_UNLOCK_NEXT = iBottomActionDelegateType7;
            IBottomActionDelegateType iBottomActionDelegateType8 = new IBottomActionDelegateType("IAA_WITH_STANDBY_MODE", 7);
            IAA_WITH_STANDBY_MODE = iBottomActionDelegateType8;
            IBottomActionDelegateType iBottomActionDelegateType9 = new IBottomActionDelegateType("LVIDEO_VIP", 8);
            LVIDEO_VIP = iBottomActionDelegateType9;
            IBottomActionDelegateType[] iBottomActionDelegateTypeArr = {iBottomActionDelegateType, iBottomActionDelegateType2, iBottomActionDelegateType3, iBottomActionDelegateType4, iBottomActionDelegateType5, iBottomActionDelegateType6, iBottomActionDelegateType7, iBottomActionDelegateType8, iBottomActionDelegateType9};
            $VALUES = iBottomActionDelegateTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(iBottomActionDelegateTypeArr);
        }

        public static IBottomActionDelegateType valueOf(String str) {
            return (IBottomActionDelegateType) Enum.valueOf(IBottomActionDelegateType.class, str);
        }

        public IBottomActionDelegateType(String str, int i) {
        }
    }
}
