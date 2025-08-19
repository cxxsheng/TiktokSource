package com.ss.android.ugc.aweme.session.pojo;

import X.C1279270jHm;
import X.InterfaceC732140Sgz;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.smartvideo.SVMediaItem;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
public interface SmartVideoModelSessionReference {
    SmartVideoModelSession dataSnapshot();

    SmartVideoModelSession dataSnapshot(String str);

    boolean getSmartVideoMusicHasChanged();

    int getSmartVideoType();

    Map<String, String> getSvExtra();

    String getSvRecommendTemplateList();

    List<MediaModel> getSvSelectedMedia();

    String getSvSelectedTemplate();

    List<SVMediaItem> getSvSelectedTemplateMediaItemList();

    String getSvSelectedTemplateTextItemList();

    void runTransaction(InterfaceC732140Sgz interfaceC732140Sgz);

    void setSmartVideoMusicHasChanged(boolean z);

    void setSmartVideoType(int i);

    void setSvExtra(Map<String, String> map);

    void setSvRecommendTemplateList(String str);

    void setSvSelectedMedia(List<MediaModel> list);

    void setSvSelectedTemplate(String str);

    void setSvSelectedTemplateMediaItemList(List<SVMediaItem> list);

    void setSvSelectedTemplateTextItemList(String str);

    public class Delegate implements SmartVideoModelSessionReference {
        public SmartVideoModelSession model;
        public C1279270jHm session;

        @Override // com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSessionReference
        public SmartVideoModelSession dataSnapshot() {
            C1279270jHm c1279270jHm = this.session;
            return (SmartVideoModelSession) c1279270jHm.LIZ(this.model, c1279270jHm.LJI);
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSessionReference
        public boolean getSmartVideoMusicHasChanged() {
            return ((Boolean) this.session.LIZIZ(Boolean.TYPE, Boolean.valueOf(this.model.getSmartVideoMusicHasChanged()), "smartVideoMusicHasChanged")).booleanValue();
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSessionReference
        public int getSmartVideoType() {
            return ((Integer) this.session.LIZIZ(Integer.TYPE, Integer.valueOf(this.model.getSmartVideoType()), "smartVideoType")).intValue();
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSessionReference
        public Map<String, String> getSvExtra() {
            return (Map) this.session.LIZJ("svExtra", this.model.getSvExtra(), new TypeToken<Map<String, String>>() { // from class: X.08BA
            }.getType());
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSessionReference
        public String getSvRecommendTemplateList() {
            return (String) this.session.LIZIZ(String.class, this.model.getSvRecommendTemplateList(), "svRecommendTemplateList");
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSessionReference
        public List<MediaModel> getSvSelectedMedia() {
            return (List) this.session.LIZJ("svSelectedMedia", this.model.getSvSelectedMedia(), new TypeToken<List<MediaModel>>() { // from class: X.0Fkd
            }.getType());
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSessionReference
        public String getSvSelectedTemplate() {
            return (String) this.session.LIZIZ(String.class, this.model.getSvSelectedTemplate(), "svSelectedTemplate");
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSessionReference
        public List<SVMediaItem> getSvSelectedTemplateMediaItemList() {
            return (List) this.session.LIZJ("svSelectedTemplateMediaItemList", this.model.getSvSelectedTemplateMediaItemList(), new TypeToken<List<SVMediaItem>>() { // from class: X.0TNE
            }.getType());
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSessionReference
        public String getSvSelectedTemplateTextItemList() {
            return (String) this.session.LIZIZ(String.class, this.model.getSvSelectedTemplateTextItemList(), "svSelectedTemplateTextItemList");
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSessionReference
        public void runTransaction(InterfaceC732140Sgz interfaceC732140Sgz) {
            this.session.LIZLLL(this.model);
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSessionReference
        public SmartVideoModelSession dataSnapshot(String str) {
            return (SmartVideoModelSession) this.session.LIZ(this.model, str);
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSessionReference
        public void setSvExtra(Map<String, String> map) {
            this.session.LJ(map, "svExtra");
            this.model.setSvExtra(map);
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSessionReference
        public void setSvRecommendTemplateList(String str) {
            this.session.LJ(str, "svRecommendTemplateList");
            this.model.setSvRecommendTemplateList(str);
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSessionReference
        public void setSvSelectedMedia(List<MediaModel> list) {
            this.session.LJ(list, "svSelectedMedia");
            this.model.setSvSelectedMedia(list);
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSessionReference
        public void setSvSelectedTemplate(String str) {
            this.session.LJ(str, "svSelectedTemplate");
            this.model.setSvSelectedTemplate(str);
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSessionReference
        public void setSvSelectedTemplateMediaItemList(List<SVMediaItem> list) {
            this.session.LJ(list, "svSelectedTemplateMediaItemList");
            this.model.setSvSelectedTemplateMediaItemList(list);
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSessionReference
        public void setSvSelectedTemplateTextItemList(String str) {
            this.session.LJ(str, "svSelectedTemplateTextItemList");
            this.model.setSvSelectedTemplateTextItemList(str);
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSessionReference
        public void setSmartVideoMusicHasChanged(boolean z) {
            this.session.LJ(Boolean.valueOf(z), "smartVideoMusicHasChanged");
            this.model.setSmartVideoMusicHasChanged(z);
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSessionReference
        public void setSmartVideoType(int i) {
            this.session.LJ(Integer.valueOf(i), "smartVideoType");
            this.model.setSmartVideoType(i);
        }

        public Delegate(SmartVideoModelSession smartVideoModelSession, C1279270jHm c1279270jHm) {
            this.model = smartVideoModelSession;
            this.session = c1279270jHm;
        }
    }
}
