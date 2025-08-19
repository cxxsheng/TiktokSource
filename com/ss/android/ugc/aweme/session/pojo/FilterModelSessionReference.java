package com.ss.android.ugc.aweme.session.pojo;

import X.C1279270jHm;
import X.InterfaceC732140Sgz;
import com.ss.ugc.aweme.creative.FilterModel;

/* loaded from: classes10.dex */
public interface FilterModelSessionReference {
    FilterModel dataSnapshot();

    FilterModel dataSnapshot(String str);

    String getEditFilterId();

    String getEditFilterLabel();

    String getEditFilterName();

    Boolean getEditedWithLightingFilter();

    int getFilter();

    Float getFilterIntensity();

    String getFilterLocalPath();

    String getSelectedFilterResId();

    void runTransaction(InterfaceC732140Sgz interfaceC732140Sgz);

    void setEditFilterId(String str);

    void setEditFilterLabel(String str);

    void setEditFilterName(String str);

    void setEditedWithLightingFilter(Boolean bool);

    void setFilter(int i);

    void setFilterIntensity(Float f);

    void setFilterLocalPath(String str);

    void setSelectedFilterResId(String str);

    /* loaded from: classes49.dex */
    public class Delegate implements FilterModelSessionReference {
        public FilterModelSession model;
        public C1279270jHm session;

        @Override // com.ss.android.ugc.aweme.session.pojo.FilterModelSessionReference
        public String getEditFilterId() {
            return (String) this.session.LIZIZ(String.class, this.model.getEditFilterId(), "editFilterId");
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.FilterModelSessionReference
        public String getEditFilterLabel() {
            return (String) this.session.LIZIZ(String.class, this.model.getEditFilterLabel(), "editFilterLabel");
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.FilterModelSessionReference
        public String getEditFilterName() {
            return (String) this.session.LIZIZ(String.class, this.model.getEditFilterName(), "editFilterName");
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.FilterModelSessionReference
        public Boolean getEditedWithLightingFilter() {
            return (Boolean) this.session.LIZIZ(Boolean.class, this.model.getEditedWithLightingFilter(), "editedWithLightingFilter");
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.FilterModelSessionReference
        public int getFilter() {
            return ((Integer) this.session.LIZIZ(Integer.TYPE, Integer.valueOf(this.model.getFilter()), "filter")).intValue();
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.FilterModelSessionReference
        public Float getFilterIntensity() {
            return (Float) this.session.LIZIZ(Float.class, this.model.getFilterIntensity(), "filterIntensity");
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.FilterModelSessionReference
        public String getFilterLocalPath() {
            return (String) this.session.LIZIZ(String.class, this.model.getFilterLocalPath(), "filterLocalPath");
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.FilterModelSessionReference
        public String getSelectedFilterResId() {
            return (String) this.session.LIZIZ(String.class, this.model.getSelectedFilterResId(), "selectedFilterResId");
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.FilterModelSessionReference
        public FilterModel dataSnapshot() {
            C1279270jHm c1279270jHm = this.session;
            FilterModelSession filterModelSession = (FilterModelSession) c1279270jHm.LIZ(this.model, c1279270jHm.LJI);
            return new FilterModel(filterModelSession.getEditFilterId(), filterModelSession.getEditedWithLightingFilter(), filterModelSession.getFilterIntensity(), filterModelSession.getFilterLocalPath(), filterModelSession.getFilter(), filterModelSession.getSelectedFilterResId(), filterModelSession.getEditFilterLabel(), filterModelSession.getEditFilterName(), filterModelSession.getSlotId());
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.FilterModelSessionReference
        public void runTransaction(InterfaceC732140Sgz interfaceC732140Sgz) {
            this.session.LIZLLL(this.model);
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.FilterModelSessionReference
        public void setEditFilterId(String str) {
            this.session.LJ(str, "editFilterId");
            this.model.setEditFilterId(str);
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.FilterModelSessionReference
        public void setEditFilterLabel(String str) {
            this.session.LJ(str, "editFilterLabel");
            this.model.setEditFilterLabel(str);
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.FilterModelSessionReference
        public void setEditFilterName(String str) {
            this.session.LJ(str, "editFilterName");
            this.model.setEditFilterName(str);
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.FilterModelSessionReference
        public void setEditedWithLightingFilter(Boolean bool) {
            this.session.LJ(bool, "editedWithLightingFilter");
            this.model.setEditedWithLightingFilter(bool);
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.FilterModelSessionReference
        public void setFilterIntensity(Float f) {
            this.session.LJ(f, "filterIntensity");
            this.model.setFilterIntensity(f);
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.FilterModelSessionReference
        public void setFilterLocalPath(String str) {
            this.session.LJ(str, "filterLocalPath");
            this.model.setFilterLocalPath(str);
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.FilterModelSessionReference
        public void setSelectedFilterResId(String str) {
            this.session.LJ(str, "selectedFilterResId");
            this.model.setSelectedFilterResId(str);
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.FilterModelSessionReference
        public void setFilter(int i) {
            this.session.LJ(Integer.valueOf(i), "filter");
            this.model.setFilter(i);
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.FilterModelSessionReference
        public FilterModel dataSnapshot(String str) {
            FilterModelSession filterModelSession = (FilterModelSession) this.session.LIZ(this.model, str);
            return new FilterModel(filterModelSession.getEditFilterId(), filterModelSession.getEditedWithLightingFilter(), filterModelSession.getFilterIntensity(), filterModelSession.getFilterLocalPath(), filterModelSession.getFilter(), filterModelSession.getSelectedFilterResId(), filterModelSession.getEditFilterLabel(), filterModelSession.getEditFilterName(), filterModelSession.getSlotId());
        }

        public Delegate(FilterModelSession filterModelSession, C1279270jHm c1279270jHm) {
            this.model = filterModelSession;
            this.session = c1279270jHm;
        }
    }
}
