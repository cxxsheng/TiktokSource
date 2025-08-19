package com.ss.android.ugc.aweme.im.service.sessionlist;

import androidx.lifecycle.Lifecycle;
import com.ss.android.ugc.aweme.im.service.sessionlist.model.BaseCellModel;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes31.dex */
public interface IIMBusinessSessionService {
    <T extends BaseCellModel> void addConversations(List<T> list, Source source);

    <T extends BaseCellModel> void deleteAndAddConversations(List<T> list, List<T> list2, Source source);

    <T extends BaseCellModel> void deleteConversations(List<T> list, Source source);

    Map<String, Object> getBusinessInfoExtra(Source source);

    BaseCellModel getConversation(String str, Source source);

    Map<String, BaseCellModel> getConversation(int i, Source source);

    int getUnreadMessageCount();

    boolean isBusinessSessionExpOpen(Source source);

    boolean isBusinessSessionTop(String str, BaseCellModel baseCellModel);

    boolean isShowEcomSession(Source source);

    void observeUnreadMessageCount(Lifecycle lifecycle, Function1<? super Integer, Unit> function1);

    void tryLoadStickTopKevaData();

    <T extends BaseCellModel> void updateConversation(T t2, Source source);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Source {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Source[] $VALUES;
        public static final Source ECOM;
        public static final Source FLOW;

        public static EnumEntries<Source> getEntries() {
            return $ENTRIES;
        }

        public static Source[] values() {
            return (Source[]) $VALUES.clone();
        }

        static {
            Source source = new Source("ECOM", 0);
            ECOM = source;
            Source source2 = new Source("FLOW", 1);
            FLOW = source2;
            Source[] sourceArr = {source, source2};
            $VALUES = sourceArr;
            $ENTRIES = EnumEntriesKt.enumEntries(sourceArr);
        }

        public static Source valueOf(String str) {
            return (Source) Enum.valueOf(Source.class, str);
        }

        public Source(String str, int i) {
        }
    }

    public static final class DefaultImpls {
        public static /* synthetic */ boolean isBusinessSessionExpOpen$default(IIMBusinessSessionService iIMBusinessSessionService, Source source, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    source = Source.ECOM;
                }
                return iIMBusinessSessionService.isBusinessSessionExpOpen(source);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isBusinessSessionExpOpen");
        }

        public static /* synthetic */ boolean isShowEcomSession$default(IIMBusinessSessionService iIMBusinessSessionService, Source source, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    source = Source.ECOM;
                }
                return iIMBusinessSessionService.isShowEcomSession(source);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isShowEcomSession");
        }

        public static /* synthetic */ void addConversations$default(IIMBusinessSessionService iIMBusinessSessionService, List list, Source source, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    source = Source.ECOM;
                }
                iIMBusinessSessionService.addConversations(list, source);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addConversations");
        }

        public static /* synthetic */ void deleteConversations$default(IIMBusinessSessionService iIMBusinessSessionService, List list, Source source, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    source = Source.ECOM;
                }
                iIMBusinessSessionService.deleteConversations(list, source);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: deleteConversations");
        }

        public static /* synthetic */ BaseCellModel getConversation$default(IIMBusinessSessionService iIMBusinessSessionService, String str, Source source, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    source = Source.ECOM;
                }
                return iIMBusinessSessionService.getConversation(str, source);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getConversation");
        }

        public static /* synthetic */ void updateConversation$default(IIMBusinessSessionService iIMBusinessSessionService, BaseCellModel baseCellModel, Source source, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    source = Source.ECOM;
                }
                iIMBusinessSessionService.updateConversation(baseCellModel, source);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateConversation");
        }
    }
}
